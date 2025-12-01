import base64
import io

import pandas as pd
from flask import Flask, jsonify
from matplotlib import pyplot as plt

from database import create_db_connection

app = Flask(__name__)

def get_base64_image(fig):
    buf = io.BytesIO()
    fig.savefig(buf, format='png', bbox_inches='tight')
    plt.close(fig) # 메모리 해제
    return base64.b64encode(buf.getvalue()).decode('utf-8')

@app.route("/api/analysis/clicks", methods=['GET'])
def get_click_analysis():
    conn = create_db_connection()
    if conn is None:
        return jsonify({"error" : "Database connection failed"}), 500

    try:
        sql_query = "SELECT link_id, click_time FROM CLICK_LOG"
        # DataFrame으로 데이터 읽기
        df = pd.read_sql(sql_query, conn)
    except Exception as e:
        print(f"Error fetching data : {e}")
        return jsonify({"error" : f"Data fetching or processing failed"}), 500

    finally:
        conn.close()

    # 데이터가 없을 경우
    if df.empty:
        return jsonify({
            "message": "Analysis setup is ready. Proceed to analysis logic.",
            "link_metrics": [],
            "total_clicks": 0
        })

    # 분석 로직
    total_clicks = len(df) # 전체 클릭 수
    click_counts = df['link_id'].value_counts() # 링크별 클릭 횟수 계산
    click_percentages = (click_counts / total_clicks) * 100 # 클릭별 클릭 비율

    # 분석 결과를 Spring에 보낼 리스트 형태로 변환
    link_metrics = []
    for link_id, count in click_counts.items():
        link_metrics.append({
            "link_id": link_id,
            "clicks": int(count), # JSON 직렬화를 위해 int로 형변환
            "percentages": round(click_percentages[link_id], 2)
        })

    # 시각화 로직 : 파이 차트 및 Base64 인코딩

    # 링크별 클릭 비율 파이 차트 생성
    fig, ax = plt.subplots(figsize=(8, 8))
    labels = [f"link {id} ({count})" for lid, count in click_counts.items()]
    ax.pie(
        click_counts,
        labels=labels,
        autopct='%1.1f%%',
        startangle=90
    )
    ax.axis('equal') # 원형으로 보이도록 설정
    ax.set_title(f"Total Clicks: {total_clicks}")

    # 그래프를 base64 문자열로 변환
    pie_chart_base64 = get_base64_image(fig)

    # 최종 JSON 응답 생성
    return jsonify({
        "total_clicks": total_clicks,
        "link_metrics": link_metrics, # 링크별 횟수 / 비율 데이터
        "pie_chart_base64": pie_chart_base64 # 파이 차트 이미지 데이터
    })



if __name__ == '__main__':
    app.run(debug=True, port=5000)