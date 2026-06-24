package com.garpinich.qrscannercsapp.data.model

enum class QrType {
    URL,
    EMAIL,
    PHONE,
    TEXT,
    SMS,
    WIFI,
    GEO,
    CONTACT,
    CALENDAR,
    UNKNOWN;

    companion object {
        fun detect(raw: String): QrType = when {
            raw.startsWith("http://") || raw.startsWith("https://") -> URL
            raw.startsWith("mailto:") -> EMAIL
            raw.startsWith("tel:") -> PHONE
            raw.startsWith("smsto:") || raw.startsWith("sms:") -> SMS
            raw.startsWith("WIFI:") -> WIFI
            raw.startsWith("geo:") -> GEO
            raw.startsWith("BEGIN:VCARD") -> CONTACT
            raw.startsWith("BEGIN:VEVENT") -> CALENDAR
            else -> UNKNOWN
        }
    }
}