import pandas as pd

# =========================
# DATASET 1: complaints_processed.csv inside dataset.csv (zip)
# =========================
df1 = pd.read_csv("dataset.csv", compression="zip")

# Keep required columns
df1 = df1[["narrative", "product"]].copy()

# Rename columns to common format
df1.rename(columns={
    "narrative": "text",
    "product": "category"
}, inplace=True)

# Remove empty text
df1.dropna(subset=["text"], inplace=True)
df1["text"] = df1["text"].astype(str).str.strip()
df1 = df1[df1["text"] != ""]

# Map complaint product -> your project category
def map_category_dataset1(product):
    product = str(product).strip().lower()

    cyber_products = {
        "credit_card",
        "credit_reporting",
        "retail_banking",
        "consumer_loan",
        "money_transfers",
        "debt_collection",
        "prepaid_card",
        "virtual_currency",
        "student_loan",
        "vehicle_loan",
        "personal_loan",
        "payday_loan"
    }

    if product in cyber_products:
        return "Cyber Crime"
    else:
        return "General Case"

df1["category"] = df1["category"].apply(map_category_dataset1)

# Add priority
def set_priority(category):
    if category == "Cyber Crime":
        return "High"
    elif category == "Serious Crime":
        return "High"
    elif category == "Theft":
        return "Normal"
    else:
        return "Low"

df1["priority"] = df1["category"].apply(set_priority)

# Keep only common final columns
df1 = df1[["text", "category", "priority"]]


# =========================
# DATASET 2: indian-crimes-from-jan-to-aug-2025.csv inside datast2.csv (zip)
# =========================
df2 = pd.read_csv("datast2.csv", compression="zip")

# We will build text from two columns:
# "Crime + Legal Section" + "Reason"
df2 = df2[["Crime + Legal Section", "Reason"]].copy()

df2.dropna(subset=["Crime + Legal Section", "Reason"], inplace=True)

# Create common text column
df2["text"] = (
    df2["Crime + Legal Section"].astype(str).str.strip() + " " +
    df2["Reason"].astype(str).str.strip()
)

# Map crime section -> your project category
def map_category_dataset2(crime_section):
    crime_section = str(crime_section).lower()

    if "murder" in crime_section or "culpable homicide" in crime_section:
        return "Serious Crime"
    elif (
        "theft" in crime_section
        or "robbery" in crime_section
        or "burglary" in crime_section
        or "snatching" in crime_section
        or "dacoity" in crime_section
    ):
        return "Theft"
    elif (
        "cyber" in crime_section
        or "fraud" in crime_section
        or "forgery" in crime_section
        or "cheating" in crime_section
    ):
        return "Cyber Crime"
    else:
        return "General Case"

df2["category"] = df2["Crime + Legal Section"].apply(map_category_dataset2)

# Add priority
df2["priority"] = df2["category"].apply(set_priority)

# Keep only common final columns
df2 = df2[["text", "category", "priority"]]

# Remove duplicates
df1.drop_duplicates(inplace=True)
df2.drop_duplicates(inplace=True)

# =========================
# MERGE BOTH DATASETS
# =========================
final_df = pd.concat([df1, df2], ignore_index=True)

# Remove empty rows again for safety
final_df.dropna(subset=["text", "category", "priority"], inplace=True)
final_df["text"] = final_df["text"].astype(str).str.strip()
final_df = final_df[final_df["text"] != ""]

# Save final dataset
final_df.to_csv("final_dataset.csv", index=False)

print("final_dataset.csv created successfully")
print(final_df.head())
print("\nCategory counts:")
print(final_df["category"].value_counts())