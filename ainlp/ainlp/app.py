from flask import Flask, request, jsonify
import joblib

app = Flask(__name__)

vectorizer = joblib.load("vectorizer.pkl")
model_category = joblib.load("model_category.pkl")
model_priority = joblib.load("model_priority.pkl")

@app.route("/analyze", methods=["POST"])
def analyze():
    try:
        data = request.get_json()

        if not data or "text" not in data:
            return jsonify({"error": "Missing 'text' in request"}), 400

        input_text = str(data["text"]).strip()

        if not input_text:
            return jsonify({"error": "Text cannot be empty"}), 400

        input_vector = vectorizer.transform([input_text])

        category = model_category.predict(input_vector)[0]
        priority = model_priority.predict(input_vector)[0]
        confidence = float(max(model_category.predict_proba(input_vector)[0]))

        return jsonify({
            "category": category,
            "priority": priority,
            "confidence": confidence
        })

    except Exception as e:
        return jsonify({"error": str(e)}), 500

if __name__ == "__main__":
    app.run(debug=True, port=5000)