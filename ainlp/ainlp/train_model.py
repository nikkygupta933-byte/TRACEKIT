import pandas as pd
import joblib

from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.linear_model import LogisticRegression

# Load final dataset
df = pd.read_csv("final_dataset.csv")

# Remove empty rows
df = df.dropna(subset=["text", "category", "priority"])
df["text"] = df["text"].astype(str).str.strip()
df = df[df["text"] != ""]

# Input and output
X = df["text"]
y_category = df["category"]
y_priority = df["priority"]

# Convert text to numbers
vectorizer = TfidfVectorizer(
    stop_words="english",
    max_features=5000
)

X_vectorized = vectorizer.fit_transform(X)

# Train category model
model_category = LogisticRegression(
    max_iter=1000,
    class_weight="balanced"
)
model_category.fit(X_vectorized, y_category)

# Train priority model
model_priority = LogisticRegression(
    max_iter=1000,
    class_weight="balanced"
)
model_priority.fit(X_vectorized, y_priority)

# Save models
joblib.dump(vectorizer, "vectorizer.pkl")
joblib.dump(model_category, "model_category.pkl")
joblib.dump(model_priority, "model_priority.pkl")

print("Models trained and saved successfully")