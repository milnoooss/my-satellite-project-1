var mlCodes = [
    {
        'code': 'eng',
        'name': 'English',
        'show_name': 'English'
}, {
        'code': 'rus',
        'name': 'Russian',
        'show_name': 'Русский'
},
    {
        'code': 'ara',
        'name': 'Arabic',
        'show_name': 'العربية'
}

];
var MLstrings = {
    "menu_1": {
        "Russian": "Подключай и cмотри ТВ",
        "English": "Plug and Play TV",
        "Arabic": "التوصيل والتشغيل"
    },
    "menu_2": {
        "Russian": "Найденные видео-ссылки",
        "English": "Send video-link to TV",
        "Arabic": "إرسال رابط الفيديوإلى التلفاز"
    },
    "menu_3": {
        "Russian": "Настройки системы",
        "English": "System settings",
        "Arabic": "ضبط النظام"
    },
    "menu_4": {
        "Russian": "Информация о системе",
        "English": "System info",
        "Arabic": "معلومات النظام"
    },
    "menu_5": {
        "Russian": "Язык",
        "English": "Language",
        "Arabic": "اللغة"
    },
    "menu_6": {
        "Russian": "Настройка времени",
        "English": "Time setup",
        "Arabic": "ضبط الوقت"
    },
    "menu_7": {
        "Russian": "Настройка сети",
        "English": "Network configuration",
        "Arabic": "الاتصال بالشبكة"
    },
    "menu_8": {
        "Russian": "Прочие настройки",
        "English": "Other settings",
        "Arabic": "إعدادات اخرى"
    },
    "menu_9": {
        "Russian": "Карта не обнаружена",
        "English": "Smartcard not detected",
        "Arabic": "البطاقة الذكيه غير موصلة"
    },
    "menu_9_1": {
        "Russian": "Карта доступа",
        "English": "Conditional Access",
        "Arabic": "Conditional Access"
    },
    "menu_10": {
        "Russian": "Спутниковое",
        "English": "Satellite",
        "Arabic": "Satellite"
    },
    "menu_11": {
        "Russian": "Проверка сигнала",
        "English": "Signal check",
        "Arabic": "Signal check"
    },
    "menu_12": {
        "Russian": "Редактировать спутник",
        "English": "Satellite editor",
        "Arabic": "تعديل القمر"
    },
    "menu_13": {
        "Russian": "Редактировать транспондер",
        "English": "TP editor",
        "Arabic": "تعديل التردد"
    },
    "menu_14": {
        "Russian": "Добавить транспондер",
        "English": "New TP",
        "Arabic": "تردد جديد"
    },
    "menu_15": {
        "Russian": "Настройка USALS",
        "English": "USALS setup",
        "Arabic": "ضبط المحرك"
    },
    "menu_16": {
        "Russian": "Наведение антенны",
        "English": "Antenna pointing",
        "Arabic": "Antenna pointing"
    },
    "menu_17": {
        "Russian": "Поиск каналов",
        "English": "Channel search",
        "Arabic": "البحث عن القنوات"
    },
    "menu_18": {
        "Russian": "Снятие отчета",
        "English": "Report creation run",
        "Arabic": "Report creation run"
    },
    "menu_19": {
        "Russian": "Нет каналов",
        "English": "No channels",
        "Arabic": "لا توجد قنوات"
    },
    "menu_19_1": {
        "Russian": "Каналы",
        "English": "Channels",
        "Arabic": "القنوات"
    },
    "menu_20": {
        "Russian": "Редактор каналов",
        "English": "Channel editor",
        "Arabic": "تعديل القنوات"
    },
    "menu_21": {
        "Russian": "Группы по жанрам",
        "English": "Groupes",
        "Arabic": "Fav. المجموعات"
    },
    "menu_22": {
        "Russian": "Удалить все каналы",
        "English": "Delete all channels",
        "Arabic": "حذف جميع القنوات"
    },
    "menu_23": {
        "Russian": "Плейлисты",
        "English": "Playlists",
        "Arabic": "قوائم التشغيل"
    },
    "menu_24": {
        "Russian": "Телегид не загружен",
        "English": "EPG data empty",
        "Arabic": "دليل برامج القنوات فارغ"
    },
    "menu_25": {
        "Russian": "Инструкции пользования",
        "English": "User Guides",
        "Arabic": "دليل القنوات"
    },
    "menu_26": {
        "Russian": "Отчеты",
        "English": "Reports",
        "Arabic": "سجل التقارير"
    },
    "menu_27": {
        "Russian": "Добавление антенны",
        "English": "Dish add",
        "Arabic": "إضافة طبق جديد"
    },
    "menu_28": {
        "Russian": 'Эфирное',
        "English": "Terrestrial",
        "Arabic": "Terrestrial"
    },
    "menu_29": {
        "Russian": 'Предпочтения',
        "English": "Preferences",
        "Arabic": "Preferences"
    },
    "menu_30": {
        "Russian": "Кабельное",
        "English": "Cable",
        "Arabic": "Cable"
    },
    "menu_31": {
        "Russian": "Sat Finder",
        "English": "Sat Finder",
        "Arabic": "Sat Finder"
    },
    "menu_32": {
        "Russian": "Анализ сигнала",
        "English": "Signal Analysis",
        "Arabic": "تحليل الإشارة"
    },
    "menu_33": {
        "Russian": "Форма сигнала",
        "English": "Signal Waveform",
        "Arabic": "شكل الإشارة"
    },
    "menu_34": {
        "Russian": "Список частот L.O.",
        "English": "L.O Frequency List",
        "Arabic": "قائمة ترددات L.O"
    },
    "menu_35": {
        "Russian": "Настройки (APP)",
        "English": "Settings (APP)",
        "Arabic": "Settings (APP)"
    },
    "app_lang_1": {
        "Russian": "Предпочтения",
        "English": "Preferences",
        "Arabic": "Preferences"
    },
    "app_lang_2": {
        "Russian": "Язык",
        "English": "Language",
        "Arabic": "اللغة"
    },
    "app_lang_3": {
        "Russian": "Уровень опыта пользователя",
        "English": "User experience level",
        "Arabic": "واجهة استخدام التطبيق"
    },
    "app_lang_4": {
        "Russian": "Начальный",
        "English": "Beginner",
        "Arabic": "Beginner"
    },
    "app_lang_5": {
        "Russian": "Профессионал",
        "English": "Professional",
        "Arabic": "محترفين"
    },
    "app_lang_6": {
        "Russian": "Тема меню",
        "English": "Menu theme",
        "Arabic": "شكل القوائم"
    },
    "app_lang_7": {
        "Russian": "День",
        "English": "Day",
        "Arabic": "نهاراً"
    },
    "app_lang_8": {
        "Russian": "Ночь",
        "English": "Night",
        "Arabic": "ليلاً"
    },
    "app_lang_9": {
        "Russian": "Отображение категорий",
        "English": "Categories view mode",
        "Arabic": "Categories view mode"
    },
    "app_lang_10": {
        "Russian": "Слайдер",
        "English": "Slider",
        "Arabic": "Slider"
    },
    "app_lang_11": {
        "Russian": "Список",
        "English": "List",
        "Arabic": "List"
    },
    "app_lang_12": {
        "Russian": "Размер иконок плейлиста",
        "English": "Playlist icons size",
        "Arabic": "Playlist icons size"
    },
    "app_lang_13": {
        "Russian": "Маленький",
        "English": "Small",
        "Arabic": "Small"
    },
    "app_lang_14": {
        "Russian": "Средний",
        "English": "Medium",
        "Arabic": "Medium"
    },
    "app_lang_15": {
        "Russian": "Большой",
        "English": "Big",
        "Arabic": "Big"
    },
    "start_page_1": {
        "Russian": "Подключение",
        "English": "Connection",
        "Arabic": "الإتصال بجهاز  الاستقبال"
    },
    "start_page_2": {
        "Russian": "Язык",
        "English": "Language",
        "Arabic": "اللغة"
    },
    "start_page_3": {
        "Russian": "IP адрес приставки",
        "English": "STB IP address",
        "Arabic": "لجهاز الاستقبال IP عنوان"
    },
    "start_page_4": {
        "Russian": "Ок",
        "English": "OK",
        "Arabic": "تم"
    },
    "start_page_5": {
        "Russian": "Отмена",
        "English": "Cancel",
        "Arabic": "الغاء"
    },
    "start_page_6": {
        "Russian": "Файл встроенной прошивки поврежден",
        "English": "Embeded STB firmware image flash.bin error",
        "Arabic": "flash.bin عطب في ملف السوفت المدمج مع التطبيق"
    },
    "start_page_7": {
        "Russian": "Файлы приложения повреждены",
        "English": "Application files are corrupted",
        "Arabic": "يوجد عطب في ملفات التطبيق"
    },
    "start_page_8": {
        "Russian": "Программное обеспечение приставки может работать только с версией приложения <span class=\"version\">1.17.x</span>",
        "English": "Current STB firmware supports application version <span class=\"version\">1.17.x</span> only",
        "Arabic": "اصدار السوفتويرالحالي بالريسيفريدعم تطبيق اصداررقم<br><span class=\"version\">1.17.x</span>"
    },
    "start_page_9": {
        "Russian": "Для работы с приложением версии <span class=\"version\">1.17.14</span> программное обеспечение приставки сейчас будет обновлено.",
        "English": "To continue with application version <span class=\"version\">1.17.14</span> firmware should be automatic updated.",
        "Arabic": "للإستمرار في استخدام تطبيق اصدار <span class=\"version\">1.17.14</span> سيتم تحديث الفيرموير تلقائيا.",
    },
    "start_page_10": {
        "Russian": "Идет загрузка, не отключайте питание",
        "English": "Downloading, do not power off or disconnect wifi",
        "Arabic": "جاري التحديث،لا تغلق الجهازأو تفصل الشبكة"
    },
    "start_page_11": {
        "Russian": "Обновление системы, не отключайте питание",
        "English": "System is updating, do not power off",
        "Arabic": "جاري تحديث النظام،لا تطفىء الجهاز"
    },
    "start_page_12": {
        "Russian": "Система перезагружается...",
        "English": "System is rebooting now...",
        "Arabic": "...جاري إعادة التشغيل"
    },
    "start_page_13": {
        "Russian": "Ок",
        "English": "OK",
        "Arabic": "تم"
    },
    "start_page_14": {
        "Russian": "Отмена",
        "English": "Cancel",
        "Arabic": "الغاء"
    },
    "start_page_15": {
        "Russian": "</br>Включите точку доступа</br>и</br>Подключитесь к WI-FI",
        "English": "</br>Switch ON HotSpot</br>and</br>Connect WI-FI",
        "Arabic": "</br>Switch ON HotSpot</br>and</br>Connect WI-FI"
    },
    "start_page_16": {
        "Russian": "Приставка<br>не обнаружена",
        "English": "STB<br>not found",
        "Arabic": " جهاز الإستقبال <br>:( غير موجود"
    },
    "start_page_17": {
        "Russian": "Идет поиск...",
        "English": "Searching...",
        "Arabic": "...جاري البحث"
    },
    "start_page_18": {
        "Russian": "Подключено",
        "English": "Connected",
        "Arabic": " :) متصل"
    },
    "start_page_19": {
        "Russian": "Имя приставки",
        "English": "STB name",
        "Arabic": "اسم الجهاز"
    },
    "start_page_20": {
        "Russian": "Имеется новая версия программного обеспечения приставки",
        "English": "New STB firmware version is avalable",
        "Arabic": "يوجد اصدار سوفتوير أحدث للريسيفر"
    },
    "start_page_21": {
        "Russian": "Для обновления войдите в меню",
        "English": "STB firmware update you can find in menu",
        "Arabic": "يمكنك تحديك سوفتوير جهازك من قائمة-معلومات النظام-ضبط النظام"
    },
    "start_page_22": {
        "Russian": "Настройка системы",
        "English": "System settings",
        "Arabic": "ضبط النظام"
    },
    "start_page_23": {
        "Russian": " - Информация о системе",
        "English": " - System info",
        "Arabic": "معلومات النظام"
    },
    "start_page_24": {
        "Russian": "Имеется прошлая версия программного обеспечения приставки",
        "English": "Old STB firmware version is avalable",
        "Arabic": "يحتوي الريسيفر علي اصدار سوفتوير أقدم"
    },
    "start_page_25": {
        "Russian": "Ок",
        "English": "OK",
        "Arabic": "نعم"
    },
    "start_page_26": {
        "Russian": "Отмена",
        "English": "Cancel",
        "Arabic": "الغاء"
    },
    "start_page_27": {
        "Russian": "Смотреть",
        "English": "Play",
        "Arabic": "تشغيل"
    },
    "start_page_28": {
        "Russian": "Плейлисты",
        "English": "Playlists",
        "Arabic": "قوائم التشغيل"
    },
    "start_page_29": {
        "Russian": "Обнаружение устройств в сети",
        "English": "Discovering devices on the network",
        "Arabic": "...جاري استكشاف الأجهزة في الشبكة"
    },
    "start_page_30": {
        "Russian": "Категории",
        "English": "Categories",
        "Arabic": "الأقسام"
    },
    "start_page_31": {
        "Russian": "Требует обновления",
        "English": "Requires upgrade",
        "Arabic": "يتطلب تحديث"
    },
    "start_page_32": {
        "Russian": "Подключение",
        "English": "Connecting",
        "Arabic": "...جاري الإتصال"
    },
    "start_page_33": {
        "Russian": "Скачать плеер",
        "English": "Download Player",
        "Arabic": "Download Player"
    },
    "start_page_34": {
        "Russian": "Скачивание... ",
        "English": "Downloading... ",
        "Arabic": "Downloading... "
    },
    "start_page_35": {
        "Russian": "Ошибка скачивания",
        "English": "Download error",
        "Arabic": "Download error"
    },
    "start_page_36": {
        "Russian": "Подключение...",
        "English": "Connecting...",
        "Arabic": "Connecting..."
    },
    "start_page_37": {
        "Russian": "Не подключено",
        "English": "Not Connected",
        "Arabic": "Not Connected"
    },
    "start_page_38": {
        "Russian": "Подключено",
        "English": "Connected",
        "Arabic": "Connected"
    },
    "start_page_39": {
        "Russian": "Связь не стабильна",
        "English": "Connection not stable",
        "Arabic": "Connection not stable"
    },
    "start_page_40": {
        "Russian": "Запрос на соединение: ",
        "English": "Connecting Request: ",
        "Arabic": "Connecting Request: "
    },
    "start_page_41": {
        "Russian": "Занято на ТВ",
        "English": "TV User",
        "Arabic": "TV User"
    },
    "start_page_42": {
        "Russian": "Поиск",
        "English": "Search",
        "Arabic": "Search"
    },
    "start_page_43": {
        "Russian": "Просмотр по сети",
        "English": "IPTV User",
        "Arabic": "IPTV User"
    },
    "start_page_44": {
        "Russian": "Занято по сети",
        "English": "APP User",
        "Arabic": "APP User"
    },
    "start_page_45": {
        "Russian": "Текущая база данных ПО приставки не совместима с новым форматом",
        "English": "Current stb fw database is not compatible with new format",
        "Arabic": "Current stb fw database is not compatible with new format"
    },
    "antenna_pointing_1": {
        "Russian": "Наведение антенны",
        "English": "Antenna pointing",
        "Arabic": "Antenna pointing"
    },
    "antenna_pointing_2": {
        "Russian": "Производитель антенны",
        "English": "Dish manufacturer",
        "Arabic": "اسم الطبق أوالمُصَنَّعٌ"
    },
    "antenna_pointing_3": {
        "Russian": "Модель антенны",
        "English": "Dish model",
        "Arabic": "نوع الطبق وخصائصه"
    },
    "antenna_pointing_4": {
        "Russian": "Смещение",
        "English": "Offset",
        "Arabic": "الاوفست"
    },
    "antenna_pointing_5": {
        "Russian": "Координаты антенны",
        "English": "Dish coordinates",
        "Arabic": "احداثيات الطبق"
    },
    "antenna_pointing_6": {
        "Russian": "Широта",
        "English": "Latitude",
        "Arabic": "خط العرض"
    },
    "antenna_pointing_7": {
        "Russian": "Долгота",
        "English": "Longitude",
        "Arabic": "خط الطول"
    },
    "antenna_pointing_8": {
        "Russian": "Ок",
        "English": "OK",
        "Arabic": "نعم"
    },
    "antenna_pointing_9": {
        "Russian": "Отмена",
        "English": "Cancel",
        "Arabic": "الغاء"
    },
    "antenna_pointing_10": {
        "Russian": "Орбитальная позиция и спутник",
        "English": "Orbital position and satellite",
        "Arabic": "القمر و موقعه المداري"
    },
    "antenna_pointing_11": {
        "Russian": "Азимут",
        "English": "Azimuth",
        "Arabic": "زاوية السمت"
    },
    "antenna_pointing_12": {
        "Russian": "Угол места",
        "English": "Elevation",
        "Arabic": "الارتفاع"
    },
    "antenna_pointing_13": {
        "Russian": "Поворот конвертера",
        "English": "LNB skew",
        "Arabic": "انحراف اللاقط"
    },
    "antenna_pointing_14": {
        "Russian": "Наклон антенны",
        "English": "Dish tilt",
        "Arabic": "ارتفاع الطبق"
    },
    "antenna_pointing_15": {
        "Russian": "Транспондер",
        "English": "Transponder",
        "Arabic": "التردد"
    },
    "antenna_pointing_16": {
        "Russian": "Режим индикатора",
        "English": "Indicator mode",
        "Arabic": "وضع مؤشر الإشارة"
    },
    "antenna_pointing_17": {
        "Russian": "Сигнал",
        "English": "Signal",
        "Arabic": "الاشارة"
    },
    "antenna_pointing_18": {
        "Russian": "Сигнал + Спектр",
        "English": "Signal + Spectrum",
        "Arabic": "الطيف + الإشارة"
    },
    "antenna_pointing_19": {
        "Russian": "Качество",
        "English": "Quality",
        "Arabic": "جودة الإشارة"
    },
    "antenna_pointing_20": {
        "Russian": "Качество сигнала",
        "English": "Signal quality",
        "Arabic": "جودة الإشارة"
    },
    "antenna_pointing_21": {
        "Russian": "Слепой поиск",
        "English": "Blind scan",
        "Arabic": "تحليل الإشارة"
    },
    "antenna_pointing_22": {
        "Russian": "Идет поиск",
        "English": "Search in progress",
        "Arabic": "...جاري البحث"
    },
    "antenna_pointing_23": {
        "Russian": "Способ выбора местоположения",
        "English": "Location input mode",
        "Arabic": "طريقة تحديد الموقع"
    },
    "antenna_pointing_24": {
        "Russian": "Ручной ввод",
        "English": "Manual",
        "Arabic": "يدوي"
    },
    "antenna_pointing_25": {
        "Russian": "Автоматически",
        "English": "Auto",
        "Arabic": "تلقائي"
    },
    "antenna_pointing_26": {
        "Russian": "Для автоматического определения координат необходимо включить геолокацию в вашем устройстве",
        "English": "Enable geolocation at your device, to get geolocation data automatic",
        "Arabic": "قم بتمكين اللوكيشن(الموقع الجغرافي)على جهازك للحصول على بيانات تحديد الموقع الجغرافي تلقائيًا"
    },
    "antenna_pointing_27": {
        "Russian": "Для автоматического определения координат необходимо включить разрешение геолокации для приложения",
        "English": "Enable geolocation permission for your application, to get geolocation data automatic",
        "Arabic": "قم بتمكين إذن تحديد الموقع الجغرافي للتطبيق أو المتصفح الخاص بك ، وذلك للحصول على بيانات الموقع الجغرافي"
    },
    "antenna_pointing_28": {
        "Russian": "Для автоматического определения координат необходимо включить разрешение использовать геолокацию в приложении",
        "English": "Enable geolocation usage in security settings, to get geolocation data automatic",
        "Arabic": "قم بالسماح بإستخدام خدمات الموقع من داخل اعدادات الأمان وذلك لامكانية تحديد موقعك بشكل تلقائي"
    },
    "antenna_pointing_29": {
        "Russian": "Север",
        "English": "North",
        "Arabic": "شمال"
    },
    "antenna_pointing_30": {
        "Russian": "Юг",
        "English": "South",
        "Arabic": "جنوب"
    },
    "antenna_pointing_31": {
        "Russian": "Неизвестный",
        "English": "Unknown",
        "Arabic": "غير معروف"
    },
    "antenna_pointing_32": {
        "Russian": "Неизвестная",
        "English": "Unknown",
        "Arabic": "غير معرف"
    },
    "dish_add_1": {
        "Russian": "Добавление антенны",
        "English": "Add dish",
        "Arabic": "أضف طبق"
    },
    "settings_info_1": {
        "Russian": "Информация о системе",
        "English": "System information",
        "Arabic": "معلومات النظام"
    },
    "settings_info_2": {
        "Russian": "Версия прошивки",
        "English": "Firmware version",
        "Arabic": "اصدار السوفتوير"
    },
    "settings_info_3": {
        "Russian": "Версия WEB-API",
        "English": "WEB-API version",
        "Arabic": "WEB-API اصدار"
    },
    "settings_info_4": {
        "Russian": "Версия баз данных",
        "English": "Database version",
        "Arabic": "اصدار قاعدة البيانات"
    },
    "settings_info_5": {
        "Russian": "Обновление прошивки",
        "English": "Firmware update",
        "Arabic": "تحديث السوفتوير"
    },
    "settings_info_6": {
        "Russian": "Откуда загружать файл",
        "English": "Where to download the file",
        "Arabic": "مكان تنزيل الملف"
    },
    "settings_info_7": {
        "Russian": "Приложение",
        "English": "Application",
        "Arabic": "البلجن"
    },
    "settings_info_8": {
        "Russian": "Выбор файла",
        "English": "File selection",
        "Arabic": "اختيار الملف"
    },
    "settings_info_9": {
        "Russian": "Режим обновления",
        "English": "Update mode",
        "Arabic": "نظام التحديث"
    },
    "settings_info_10": {
        "Russian": "Приложение",
        "English": "Application",
        "Arabic": "سوفت فقط"
    },
    "settings_info_11": {
        "Russian": "Полный образ",
        "English": "Full image",
        "Arabic": "صورة كامله"
    },
    "settings_info_12": {
        "Russian": "Файл прошивки",
        "English": "Firmware file",
        "Arabic": "ملف تحديث السوفتوير"
    },
    "settings_info_13": {
        "Russian": "Ок",
        "English": "OK",
        "Arabic": " !تطبيق"
    },
    "settings_info_14": {
        "Russian": "Отмена",
        "English": "Cancel",
        "Arabic": "الغاء"
    },
    "settings_info_15": {
        "Russian": "Неверный файл встроенной прошивки",
        "English": "Invalid STB firmware file",
        "Arabic": "ملف التحديث غير صالح"
    },
    "settings_info_16": {
        "Russian": "Программное обеспечение приставки может работать только с версией приложения <span class=\"version\">1.17.x</span>",
        "English": "Current STB firmware supports application version <span class=\"version\">1.17.x</span> only",
        "Arabic": "إصدار سوفت الريسيفر الحالي يدعم تطبيق إصدار <br><span class=\"version\">1.17.x</span>"
    },
    "settings_info_17": {
        "Russian": "Идет загрузка, не отключайте питание",
        "English": "Downloading, do not power off",
        "Arabic": "جاري التنزيل لاتغلق الجهاز"
    },
    "settings_info_18": {
        "Russian": "Обновление системы, не отключайте питание",
        "English": "System is updating, do not power off",
        "Arabic": "النظام يقوم بالتحديث لاتغلق الجهاز"
    },
    "settings_info_19": {
        "Russian": "Система перезагружается...",
        "English": "System is rebooting…",
        "Arabic": "...جاري اعادة تشغيل الجهاز"
    },
    "settings_info_20": {
        "Russian": "Сброс в заводские настройки",
        "English": "Factory reset",
        "Arabic": "اعادة تعين ضبط المصنع"
    },
    "settings_info_21": {
        "Russian": "Для сброса введите пароль",
        "English": "Enter password to reset",
        "Arabic": "ادخل كلمة السر لاعادة التعين"
    },
    "settings_info_22": {
        "Russian": "Текущая база данных ПО приставки не совместима с новым форматом",
        "English": "Current stb fw database is not compatible with new format",
        "Arabic": "Current stb fw database is not compatible with new format"
    },
    "settings_language_1": {
        "Russian": "Язык",
        "English": "Language",
        "Arabic": "اللغة"
    },
    "settings_language_2": {
        "Russian": "Язык интерфейса приставки",
        "English": "STB interface language",
        "Arabic": "لغة القائمة للريسيفر"
    },
    "settings_language_3": {
        "Russian": "Основной язык аудио",
        "English": "Primary audio language",
        "Arabic": "اللغه الصوتية الاولى"
    },
    "settings_language_4": {
        "Russian": "Дополнительный язык аудио",
        "English": "Secondary audio language",
        "Arabic": "اللغه الصوتية الثانيه"
    },
    "settings_language_5": {
        "Russian": "Язык субтитров",
        "English": "Subtitle language",
        "Arabic": "لغة الترجمة"
    },
    "settings_network_1": {
        "Russian": "Настройка сети",
        "English": "Network configuration",
        "Arabic": "اعدادات الشبكة"
    },
    "settings_network_2": {
        "Russian": "Имя приставки",
        "English": "STB name",
        "Arabic": "اسم الجهاز"
    },
    "settings_network_3": {
        "Russian": "Домашняя WIFI сеть",
        "English": "Home WIFI network",
        "Arabic": " المنزليه WIFI شبكة"
    },
    "settings_network_4": {
        "Russian": "Имя точки доступа",
        "English": "Access point name",
        "Arabic": "اسم الواي فاي"
    },
    "settings_network_5": {
        "Russian": "Пароль",
        "English": "Password",
        "Arabic": "الرقم السري"
    },
    "settings_network_6": {
        "Russian": "Мобильная WIFI сеть",
        "English": "Mobile WIFI network",
        "Arabic": "للهاتف WIFI شبكة "
    },
    "settings_network_7": {
        "Russian": "Новые настройки приведут к перезагрузке приставки",
        "English": "New settings will reboot the STB",
        "Arabic": "اعدادت جديدة سوف يتم اعادة تشغيل الجهاز"
    },
    "settings_network_8": {
        "Russian": "Ок",
        "English": "OK",
        "Arabic": "حفظ"
    },
    "settings_network_9": {
        "Russian": "Отмена",
        "English": "Cancel",
        "Arabic": "الغاء"
    },
    "settings_network_10": {
        "Russian": "Система перезагружается...",
        "English": "System is rebooting...",
        "Arabic": "...جاري اعادة تشغيل الجهاز"
    },
    "settings_others_1": {
        "Russian": "Прочие настройки",
        "English": "Other settings",
        "Arabic": "إعدادات اخرى"
    },
    "settings_others_2": {
        "Russian": "Настройки аудио-видео",
        "English": "AV settings",
        "Arabic": "إعدادات الصوت والصورة"
    },
    "settings_others_3": {
        "Russian": "ТВ система",
        "English": "TV system ",
        "Arabic": "نظام الألوان"
    },
    "settings_others_4": {
        "Russian": "Разрешение видео",
        "English": "Video resolution",
        "Arabic": "دقة الفيديو"
    },
    "settings_others_5": {
        "Russian": "Соотношение сторон",
        "English": "Aspect mode",
        "Arabic": "أبعاد الصورة"
    },
    "settings_others_6": {
        "Russian": "Видео эффекты",
        "English": "Video effects",
        "Arabic": "تأثيرات الفيديو"
    },
    "settings_others_7": {
        "Russian": "Выход аудио",
        "English": "Audio out",
        "Arabic": "مخرج الصوت"
    },
    "settings_others_8": {
        "Russian": "Настройка сообщений",
        "English": "OSD setting",
        "Arabic": "OSD اعدادات "
    },
    "settings_others_9": {
        "Russian": "Субтитры",
        "English": "Subtitle",
        "Arabic": "الترجمه"
    },
    "settings_others_10": {
        "Russian": "Вкл",
        "English": "On",
        "Arabic": "تشغيل"
    },
    "settings_others_11": {
        "Russian": "Выкл",
        "English": "Off",
        "Arabic": "اغلاق"
    },
    "settings_others_12": {
        "Russian": "Отображение инфобанера",
        "English": "OSD timeout",
        "Arabic": "OSD مؤقت"
    },
    "settings_others_13": {
        "Russian": "Прозрачность инфобанера",
        "English": "OSD transparency",
        "Arabic": "نسبة الشفافية"
    },
    "settings_others_14": {
        "Russian": "Ок",
        "English": "OK",
        "Arabic": "نعم"
    },
    "settings_others_15": {
        "Russian": "Отмена",
        "English": "Cancel",
        "Arabic": "الغاء"
    },
    "settings_others_16": {
        "Russian": "Настройка HDD",
        "English": "HDD configuration",
        "Arabic": "HDD اعدادات "
    },
    "settings_others_17": {
        "Russian": "Диск по умолчанию",
        "English": "Default drive",
        "Arabic": "التخزين الافتراضي"
    },
    "settings_others_18": {
        "Russian": "Таймшифт",
        "English": "TimeShift",
        "Arabic": "TimeShift/تايم شيفت"
    },
    "settings_others_19": {
        "Russian": "PAL",
        "English": "PAL",
        "Arabic": "PAL"
    },
    "settings_others_20": {
        "Russian": "NTSC",
        "English": "NTSC",
        "Arabic": "NTSC"
    },
    "settings_others_21": {
        "Russian": "Авто",
        "English": "Auto",
        "Arabic": "تلقائي"
    },
    "settings_others_22": {
        "Russian": "480i",
        "English": "480i",
        "Arabic": "480i"
    },
    "settings_others_23": {
        "Russian": "576i",
        "English": "576i",
        "Arabic": "576i"
    },
    "settings_others_24": {
        "Russian": "576p",
        "English": "576p",
        "Arabic": "576p"
    },
    "settings_others_25": {
        "Russian": "720p",
        "English": "720p",
        "Arabic": "720p"
    },
    "settings_others_26": {
        "Russian": "1080i",
        "English": "1080i",
        "Arabic": "1080i"
    },
    "settings_others_27": {
        "Russian": "1080p",
        "English": "1080p",
        "Arabic": "1080p"
    },
    "settings_others_28": {
        "Russian": "Авто",
        "English": "Auto",
        "Arabic": "تلقائي"
    },
    "settings_others_29": {
        "Russian": "4:3LB",
        "English": "4:3LB",
        "Arabic": "4:3LB"
    },
    "settings_others_30": {
        "Russian": "4:3PS",
        "English": "4:3PS",
        "Arabic": "4:3PS"
    },
    "settings_others_31": {
        "Russian": "16:9",
        "English": "16:9",
        "Arabic": "16:9"
    },
    "settings_others_32": {
        "Russian": "Авто",
        "English": "Auto",
        "Arabic": "تلقائي"
    },
    "settings_others_33": {
        "Russian": "Standard",
        "English": "Standard",
        "Arabic": "أساسي"
    },
    "settings_others_34": {
        "Russian": "Default",
        "English": "Default",
        "Arabic": "افتراضي"
    },
    "settings_others_35": {
        "Russian": "VIVID",
        "English": "VIVID",
        "Arabic": "VIVID"
    },
    "settings_others_36": {
        "Russian": "LPCM",
        "English": "LPCM",
        "Arabic": "LPCM"
    },
    "settings_others_37": {
        "Russian": "BS",
        "English": "BS",
        "Arabic": "BS"
    },
    "settings_others_38": {
        "Russian": "SPDIF",
        "English": "SPDIF",
        "Arabic": "SPDIF"
    },
    "settings_others_39": {
        "Russian": "Авто",
        "English": "Auto",
        "Arabic": "تلقائي"
    },
    "settings_time_1": {
        "Russian": "Настройка времени",
        "English": "Time setting",
        "Arabic": "ضبط الوقت"
    },
    "settings_time_2": {
        "Russian": "Сигнал GMT",
        "English": "GMT signal",
        "Arabic": "GMT signal"
    },
    "settings_time_3": {
        "Russian": "Вкл",
        "English": "On",
        "Arabic": "تفعيل"
    },
    "settings_time_4": {
        "Russian": "Выкл",
        "English": "Off",
        "Arabic": "تعطيل"
    },
    "settings_time_5": {
        "Russian": "Часовой пояс",
        "English": "GMT offset",
        "Arabic": "GMTفرق توقيت"
    },
    "settings_time_6": {
        "Russian": "Летнее время",
        "English": "Summer time",
        "Arabic": "التوقيت الصيفي"
    },
    "tuning_antenna_1": {
        "Russian": "Проверка сигнала",
        "English": "Signal check",
        "Arabic": "Signal check"
    },
    "tuning_antenna_2": {
        "Russian": "Орбитальная позиция и спутник",
        "English": "Orbital position and satellite",
        "Arabic": "القمر و موقعه المداري"
    },
    "tuning_antenna_3": {
        "Russian": "Частота гетеродина",
        "English": "L.O. frequency",
        "Arabic": "L.O. frequency"
    },
    "tuning_antenna_4": {
        "Russian": "Вкл",
        "English": "On",
        "Arabic": "تفعيل"
    },
    "tuning_antenna_5": {
        "Russian": "Выкл",
        "English": "Off",
        "Arabic": "اغلاق"
    },
    "tuning_antenna_6": {
        "Russian": "Питание",
        "English": "LNB power",
        "Arabic": "طاقة اللاقط"
    },
    "tuning_antenna_7": {
        "Russian": "13/18В",
        "English": "13/18V",
        "Arabic": "13/18V"
    },
    "tuning_antenna_8": {
        "Russian": "13В",
        "English": "13V",
        "Arabic": "13V"
    },
    "tuning_antenna_9": {
        "Russian": "18В",
        "English": "18V",
        "Arabic": "18V"
    },
    "tuning_antenna_10": {
        "Russian": "Мотор",
        "English": "Motor",
        "Arabic": "المحرك التلقائي/الماتور"
    },
    "tuning_antenna_11": {
        "Russian": "Транспондер",
        "English": "Transponder",
        "Arabic": "التردد"
    },
    "tuning_antenna_12": {
        "Russian": "Качество сигнала",
        "English": "Signal quality",
        "Arabic": "جودة الاشارة"
    },
    "tuning_antenna_13": {
        "Russian": "Отключен",
        "English": "Disabled",
        "Arabic": "تعطيل"
    },
    "tuning_antenna_14": {
        "Russian": "DiSEqC1.2",
        "English": "DiSEqC1.2",
        "Arabic": "DiSEqC1.2"
    },
    "tuning_antenna_15": {
        "Russian": "USALS",
        "English": "USALS",
        "Arabic": "USALS"
    },
    "tuning_antenna_16": {
        "Russian": "3D функция",
        "English": "3D function",
        "Arabic": "3D خاصية"
    },
    "tuning_antenna_17": {
        "Russian": "Серийный номер конвертора",
        "English": "3D LNB serial number",
        "Arabic": "3D الرقم التلسلي للاقط "
    },
    "tuning_antenna_18": {
        "Russian": "Авто",
        "English": "Auto",
        "Arabic": "آلي"
    },
    "tuning_antenna_19": {
        "Russian": "Регион",
        "English": "Country",
        "Arabic": "Country"
    },
    "tuning_antenna_20": {
        "Russian": "Питание",
        "English": "Power",
        "Arabic": "Power"
    },
    "tuning_antenna_20": {
        "Russian": "Питание",
        "English": "Power",
        "Arabic": "Power"
    },
    "tuning_antenna_21": {
        "Russian": "5В",
        "English": "5V",
        "Arabic": "5V"
    },
    "tuning_antenna_22": {
        "Russian": "12В",
        "English": "12V",
        "Arabic": "12V"
    },
    "tuning_antenna_23": {
        "Russian": "Канал: частота (полоса), МГц",
        "English": "Channel: Frequency (Bandwidth), MHz",
        "Arabic": "Channel: Frequency (Bandwidth), MHz"
    },
    "tuning_antenna_24": {
        "Russian": "Задать новую скорость потока",
        "English": "Set up new Symbol Rate",
        "Arabic": "Set up new Symbol Rate"
    },
    "tuning_antenna_25": {
        "Russian": "Модуляция",
        "English": "Modulation",
        "Arabic": "Modulation"
    },
    "tuning_antenna_26": {
        "Russian": "Канал: частота, МГц (символьная скорость)",
        "English": "Channel: Frequency, MHz (SR)",
        "Arabic": "Channel: Frequency, MHz (SR)"
    },
    "js_signal_bad": {
        "Russian": "Плохо",
        "English": "Bad",
        "Arabic": "سيئة"
    },
    "js_signal_good": {
        "Russian": "Хорошо",
        "English": "Good",
        "Arabic": "جيدة"
    },
    "js_signal_fine": {
        "Russian": "Отлично",
        "English": "Fine",
        "Arabic": "ممتازة"
    },
    "js_translate_1": {
        "Russian": "Нет FEC",
        "English": "No FEC",
        "Arabic": "FEC لايوجد "
    },
    "js_translate_2": {
        "Russian": "ТВ",
        "English": "TV",
        "Arabic": "تلفزيون"
    },
    "js_translate_3": {
        "Russian": "Радио",
        "English": "Radio",
        "Arabic": "راديو"
    },
    "js_translate_4": {
        "Russian": "Все каналы",
        "English": "All Channels",
        "Arabic": "جميع القنوات"
    },
    "js_translate_5": {
        "Russian": "Остальное",
        "English": "Others",
        "Arabic": "أخرى"
    },
    "js_translate_6": {
        "Russian": "Категории",
        "English": "Categories",
        "Arabic": "Categories"
    },
    "search_channels_1": {
        "Russian": "Поиск каналов",
        "English": "Channels search",
        "Arabic": "البحث عن القنوات"
    },
    "search_channels_2": {
        "Russian": "Орбитальная позиция и спутник",
        "English": "Orbital position and satellite",
        "Arabic": "القمر و موقعه المداري"
    },
    "search_channels_3": {
        "Russian": "Транспондер",
        "English": "Transponder",
        "Arabic": "التردد"
    },
    "search_channels_4": {
        "Russian": "Режим сканирования",
        "English": "Scan mode",
        "Arabic": "نوع البحث"
    },
    "search_channels_5": {
        "Russian": "Транспондер",
        "English": "Transponder",
        "Arabic": "التردد"
    },
    "search_channels_6": {
        "Russian": "Спутник",
        "English": "Satellite",
        "Arabic": "القمر"
    },
    "search_channels_7": {
        "Russian": "Слепой",
        "English": "Blind",
        "Arabic": "البحث الاعمى"
    },
    "search_channels_8": {
        "Russian": "Поиск сети",
        "English": "NIT search",
        "Arabic": "بحث شبكة"
    },
    "search_channels_9": {
        "Russian": "Выкл",
        "English": "Off",
        "Arabic": "اغلاق"
    },
    "search_channels_10": {
        "Russian": "Вкл",
        "English": "On",
        "Arabic": "تفعيل"
    },
    "search_channels_11": {
        "Russian": "Кодирование",
        "English": "Encryption",
        "Arabic": "مشفر"
    },
    "search_channels_12": {
        "Russian": "Открытые",
        "English": "FTA",
        "Arabic": "مفتوح"
    },
    "search_channels_13": {
        "Russian": "Все",
        "English": "All",
        "Arabic": "الكل"
    },
    "search_channels_14": {
        "Russian": "Тип каналов",
        "English": "Channels type",
        "Arabic": "نوع القنوات"
    },
    "search_channels_15": {
        "Russian": "Все",
        "English": "All",
        "Arabic": "الكل"
    },
    "search_channels_16": {
        "Russian": "ТВ",
        "English": "TV",
        "Arabic": "تلفزيون"
    },
    "search_channels_17": {
        "Russian": "Радио",
        "English": "Radio",
        "Arabic": "راديو"
    },
    "search_channels_18": {
        "Russian": "Всего найдено каналов: <span class=\"all-count\"></span>",
        "English": "Found channels: <span class=\"all-count\"></span>",
        "Arabic": "عدد القنوات الملتقطة:<span class=\"all-count\"></span>"
    },
    "search_channels_19": {
        "Russian": "Сканировать",
        "English": "Scan",
        "Arabic": "البحث"
    },
    "search_channels_20": {
        "Russian": "Поиск прекращен. Сбой системы.",
        "English": "Search terminated. System crash.",
        "Arabic": "توقف البحث اجباريا! بسبب تعطل النظام"
    },
    "search_channels_21": {
        "Russian": "Поиск прекращен. Память приставки переполнена.",
        "English": "Search terminated. The STB memory is full.",
        "Arabic": "توقف البحث اجباريا!الذاكره ممتلئة"
    },
    "search_channels_22": {
        "Russian": "<p>Для устранения проблемы:<br>- проверьте настройки антенны<br>- восстановите базу данных из резервной копии<br>- сделайте сброс в заводские настройки.<br> После этого поиск можно повторить.</p>",
        "English": "<p>To fix the problem:<br>- check the antenna settings<br>- restore the database from a backup copy<br> - make a factory reset.<br> After that you can repeat the search.</p>",
        "Arabic": "<p>:لحل المشكله<br>افحص اعدادت الهوائي-<br>استعادة النسخه الاحتياطيه من قاعدة البيانات-<br>قم بإعادة ضبط المصنع-<br>بعد ذلك يمكنك إعادةالبحث-</p>"
    },
    "search_channels_23": {
        "Russian": "<p>Для освобождения памяти удалите ненужные каналы.<br>После этого поиск можно повторить.</p>",
        "English": "<p>Delete unnecessary channels to free memory.<br>After that you can repeat the search.</p>",
        "Arabic": "<p>احذف القنوات الغير مهمه لتفريغ الذاكره<br>بعد ذلك تستطيع اعادةالبحث عن القنوات</p>"
    },
    "search_channels_24": {
        "Russian": "Поиск завершен",
        "English": "Search completed",
        "Arabic": "انتهت عملية البحث"
    },
    "search_channels_25": {
        "Russian": "Качество сигнала",
        "English": "Signal quality",
        "Arabic": "جودة الاشارة"
    },
    "search_channels_26": {
        "Russian": "Идет проверка системы",
        "English": "System check in progress",
        "Arabic": "...جاري الفحص، برجاء الانتظار"
    },
    "search_channels_27": {
        "Russian": "Для обеспечения дальнейшей надежной работы приставки проводится проверка состояния системы и результаты сохранятся в отчет",
        "English": "To ensure further reliable operation of the STB, the system status is checking now and the results are saved in a report.",
        "Arabic": "...لضمان أداء أفضل ومقارنة لاحقة، جاري إنشاء تقرير مبدئي لأول مرة فقط، برجاء الانتظار"
    },
    "search_channels_28": {
        "Russian": "Найдено каналов:",
        "English": "Found channels:",
        "Arabic": "عدد القنوات"
    },
    "search_channels_29": {
        "Russian": "Идет поиск",
        "English": "Searching",
        "Arabic": "...جاري البحث"
    },
    "search_channels_30": {
        "Russian": "Скачать",
        "English": "Download",
        "Arabic": "تحميل"
    },
    "search_channels_31": {
        "Russian": "Все частоты",
        "English": "All frequencies",
        "Arabic": "All frequencies"
    },
    "search_channels_32": {
        "Russian": "Частота",
        "English": "Frequency",
        "Arabic": "Frequency"
    },
    "search_channels_33": {
        "Russian": "Канал: частота, МГц (символьная скорость)",
        "English": "Channel: Frequency, MHz (SR)",
        "Arabic": "Channel: Frequency, MHz (SR)"
    },
    "card_info_1": {
        "Russian": "Карта доступа",
        "English": "Conditional Access",
        "Arabic": "Conditional Access"
    },
    "card_info_2": {
        "Russian": "Номер и версия карты",
        "English": "Card number and version",
        "Arabic": "رقم البطاقه و الاصدار"
    },
    "card_info_3": {
        "Russian": "Имя пакета услуг",
        "English": "Package name",
        "Arabic": "Package name"
    },
    "card_info_4": {
        "Russian": "Подписки на пакеты услуг",
        "English": "Subscriptions",
        "Arabic": "الاشتراكات"
    },
    "card_info_5": {
        "Russian": "Период:",
        "English": "Period:",
        "Arabic": "الفترة"
    },
    "card_info_6": {
        "Russian": "Class, ID пакета:",
        "English": "Package Class, ID:",
        "Arabic": "Package Class, ID:"
    },
    "card_info_7": {
        "Russian": "Имя пакета:",
        "English": "Package name:",
        "Arabic": "Package name:"
    },
    "card_info_8": {
        "Russian": "Номер карты",
        "English": "Card number",
        "Arabic": "Card number"
    },
    "card_info_9": {
        "Russian": "Карта доступа не вставлена",
        "English": "Smartcard not inserted",
        "Arabic": "Smartcard not inserted"
    },
    "card_info_10": {
        "Russian": "Карта доступа не распознана",
        "English": "Smartcard not recognized",
        "Arabic": "Smartcard not recognized"
    },
    "card_info_11": {
        "Russian": "Доступ к карте по сети",
        "English": "Access over the network",
        "Arabic": "Access over the network"
    },
    "report_generate_1": {
        "Russian": "Снятие отчета",
        "English": "Report creation run",
        "Arabic": "Report creation run"
    },
    "report_generate_2": {
        "Russian": "Орбитальная позиция и спутник",
        "English": "Orbital position and satellite",
        "Arabic": "القمر وموقعه المداري"
    },
    "report_generate_3": {
        "Russian": "Транспондер",
        "English": "Transponder",
        "Arabic": "التردد"
    },
    "report_generate_4": {
        "Russian": "Снять отчет",
        "English": "Create report",
        "Arabic": "إنشاء تقرير"
    },
    "report_generate_5": {
        "Russian": "Проверка сигнала транспондеров",
        "English": "Transponders signal check",
        "Arabic": "...جاري فحص إشارة كل الترددات، برجاء الإنتظار"
    },
    "report_generate_6": {
        "Russian": "Снятие отчета завершено.",
        "English": "Report completed.",
        "Arabic": ".تم انشاء التقرير"
    },
    "report_generate_7": {
        "Russian": "Качество сигнала",
        "English": "Signal quality",
        "Arabic": "جودة الاشارة"
    },
    "report_generate_8": {
        "Russian": "Вид диагностической проверки",
        "English": "Diagnostic report type",
        "Arabic": "نوع التقرير"
    },
    "report_generate_9": {
        "Russian": "Текущие измерения",
        "English": "Regular measures",
        "Arabic": "Regular قياسات اعتيادية"
    },
    "report_generate_10": {
        "Russian": "Образец, на крыше",
        "English": "Reference, at roof",
        "Arabic": "بجانب الطبق, at roof"
    },
    "report_generate_11": {
        "Russian": "Образец, в комнате",
        "English": "Reference, in room",
        "Arabic": "من الغرفة, in room"
    },
    "report_generate_12": {
        "Russian": "Поделиться",
        "English": "Share",
        "Arabic": "مشاركة"
    },
    "report_generate_13": {
        "Russian": "Результаты автоматизированой диагностики",
        "English": "Results of automated diagnostic",
        "Arabic": "نتائج الفحص الآلي"
    },
    "report_generate_14": {
        "Russian": "Снятие спектра сигнала",
        "English": "Spectrum capturing...",
        "Arabic": "...جاري إنشاء خرائط الطيف الترددي"
    },
    "play_list_hunter_1": {
        "Russian": "Найденные видео-ссылки",
        "English": "Searched links",
        "Arabic": "روابط تم العثور عليها"
    },
    "play_list_hunter_2": {
        "Russian": "Смотреть на ТВ",
        "English": "See on TV",
        "Arabic": "شاهد على التلفاز"
    },
    "play_list_hunter_3": {
        "Russian": "Копировать",
        "English": "Copy",
        "Arabic": "نسخ"
    },
    "play_list_hunter_4": {
        "Russian": "Ссылки не найдены",
        "English": "Links not founds",
        "Arabic": "لم يتم العثور على روابط"
    },
    "channel_editor_1": {
        "Russian": "Редактор каналов",
        "English": "Channel editor",
        "Arabic": "تعديل القنوات"
    },
    "channel_editor_2": {
        "Russian": "Передвинуть к",
        "English": "Move to",
        "Arabic": "نقل الى مسلسل:"
    },
    "channel_editor_3": {
        "Russian": "Переместить",
        "English": "Move",
        "Arabic": "تحريك"
    },
    "channel_editor_3_1": {
        "Russian": "OK",
        "English": "OK",
        "Arabic": "نعم"
    },
    "channel_editor_4": {
        "Russian": "Добавить в категории",
        "English": "Add to categories",
        "Arabic": "إضافة الى المفضلة"
    },
    "channel_editor_5": {
        "Russian": "Сохранить",
        "English": "Save",
        "Arabic": "حفظ"
    },
    "channel_editor_5_1": {
        "Russian": "OK",
        "English": "OK",
        "Arabic": "نعم"
    },
    "channel_editor_6": {
        "Russian": "Сохранить и перезагрузить",
        "English": "Save and reload",
        "Arabic": "حفظ واعادة تحميل"
    },
    "channel_editor_7": {
        "Russian": "Удалить из избранной группы",
        "English": "Delete from favorite",
        "Arabic": "حذف من المفضله"
    },
    "channel_editor_8": {
        "Russian": "Отмена",
        "English": "Cancel",
        "Arabic": "الغاء"
    },
    "channel_editor_9": {
        "Russian": "Орбитальная позиция и спутник",
        "English": "Orbital position and satellite",
        "Arabic": "القمر وموقعه المداري"
    },
    "channel_editor_10": {
        "Russian": "Все",
        "English": "All",
        "Arabic": "الكل"
    },
    "channel_editor_11": {
        "Russian": "Категории каналов по группам",
        "English": "Favorite groups",
        "Arabic": "مجموعات المفضلة"
    },
    "channel_editor_12": {
        "Russian": "Все каналы",
        "English": "All Channels",
        "Arabic": "جميع القنوات "
    },
    "channel_editor_13": {
        "Russian": "Установить флаг пропуска",
        "English": "Set skip flag",
        "Arabic": "إخفاء"
    },
    "channel_editor_14": {
        "Russian": "Удалить флаг пропуска",
        "English": "Delete skip flag",
        "Arabic": "إلغاء إخفاء"
    },
    "channel_editor_15": {
        "Russian": "Выберите действие",
        "English": "Select action",
        "Arabic": "اختيار الحركة"
    },
    "channel_editor_16": {
        "Russian": "Переименовать",
        "English": "Rename",
        "Arabic": "اعادة تسمية"
    },
    "favorites_editor_1": {
        "Russian": "Группы по жанрам",
        "English": "Groupes",
        "Arabic": "Fav. المجموعات"
    },
    "favorites_editor_2": {
        "Russian": "Выберите действие",
        "English": "Select action",
        "Arabic": "اختيار الحركة"
    },
    "favorites_editor_3": {
        "Russian": "Переименовать",
        "English": "Rename",
        "Arabic": "إعادة تسمية"
    },
    "favorites_editor_4": {
        "Russian": "Сохранить",
        "English": "Save",
        "Arabic": "حفظ"
    },
    "report_list_1": {
        "Russian": "Отчеты",
        "English": "Reports",
        "Arabic": "Reports"
    },
    "report_list_2": {
        "Russian": "Отчеты доступные для анализа",
        "English": "Reports available for analyzing",
        "Arabic": "التقارير المتاحة للتحليل"
    },
    "report_list_3": {
        "Russian": "Выберите отчет",
        "English": "Select report",
        "Arabic": "اختيار التقرير"
    },
    "report_list_4": {
        "Russian": "Поделиться",
        "English": "Share",
        "Arabic": "مشاركة"
    },
    "play_list_1": {
        "Russian": "Список плейлистов",
        "English": "Playlists",
        "Arabic": "قوائم التشغيل"
    },
    "play_list_2": {
        "Russian": "Плейлисты доступные к скачиванию",
        "English": "Playlists available for downloading",
        "Arabic": "قوائم التشغيل المتاحة للتحميل"
    }
};
