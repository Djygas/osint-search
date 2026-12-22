package com.jb.osintsearch.model

/** Типы обнаруженных сущностей. */
enum class EntityType(val title: String, val iconRes: Int) {
    PHONE("Телефон", com.jb.osintsearch.R.drawable.ic_phone),
    EMAIL("Email", com.jb.osintsearch.R.drawable.ic_email),
    TELEGRAM("Telegram", com.jb.osintsearch.R.drawable.ic_telegram),
    NAME("ФИО", com.jb.osintsearch.R.drawable.ic_person),
    PASSWORD("Пароль", com.jb.osintsearch.R.drawable.ic_person),
    CAR("Автомобиль", com.jb.osintsearch.R.drawable.ic_car),
    CADASTR("Кадастр", com.jb.osintsearch.R.drawable.ic_car),
    CRYPTO("Криптокошелёк", com.jb.osintsearch.R.drawable.ic_crypto),
    IP("IP / Домен", com.jb.osintsearch.R.drawable.ic_face_scan),
    INSN_SNILS("ИНН / СНИЛС", com.jb.osintsearch.R.drawable.ic_person),
    LOGIN("Логин", com.jb.osintsearch.R.drawable.ic_person),
    FACE("Лицо", com.jb.osintsearch.R.drawable.ic_face_scan);
}