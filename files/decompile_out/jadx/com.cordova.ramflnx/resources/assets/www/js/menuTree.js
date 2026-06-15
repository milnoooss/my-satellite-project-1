var menuTree;
(function ($) {
    $(function () {
        // var global_t_menuCreateA = false;
        function menuCreateA(link, text, lang, translate_id, class_list) {
            var a = document.createElement('a');
            a.href = link;
            a.innerText = text;
            a.classList = 'a-menu-item';
            // if (global_t_menuCreateA)
            a.target = '_self';
            // else
            //   global_t_menuCreateA = true;
            if (class_list) {
                jQuery(a).addClass(class_list);
            }
            jQuery(a).attr('data-mlr-text', translate_id);
            jQuery(a).attr('data-mlr-text-orig', translate_id);
            return a;
        }

        function menuCreateSpan(text, lang, translate_id, class_list) {
            var a = document.createElement('span');
            a.innerText = text;
            a.classList = 'a-menu-item';
            if (class_list) {
                jQuery(a).addClass(class_list);
            }
            jQuery(a).attr('data-mlr-text', translate_id);
            jQuery(a).attr('data-mlr-text-orig', translate_id);
            return a;
        }

        function menuCreateLi(class_list, element, is_child) {
            var li = document.createElement('li');
            li.classList = class_list;
            if (is_child == undefined) is_child = false;
            lang = 'Russian';
            if (localStorage['lang']) lang = localStorage['lang'];
            if (element.nolink != undefined && element.nolink) li.append(menuCreateSpan(element.name, lang, element.translate_id, element.class));
            else li.append(menuCreateA(element.link, element.name, lang, element.translate_id, element.class));
            if (element.children) {
                if (element.children.length > 0) {
                    if (!is_child) li.classList += ' li-menu-item-have-children';
                    // console.log(is_child,element);
                    li.append(menuCreateUl('menu-children', element.children, true));
                }
            }
            return li;
        }

        function menuCreateUl(class_list, tree_menu, is_children) {
            var ul = document.createElement('ul');
            ul.classList = class_list;
            // console.log(is_children);
            if (is_children == undefined) is_children = false;
            // console.log(is_children);
            for (key1 in tree_menu) {
                li = menuCreateLi('li-menu-item', tree_menu[key1], is_children);
                ul.append(li);
            }
            return ul;
        }

        function menuCreatefromTree() {
            if (localStorage['app'] == "beginner") {
                menuTree = [{
                    name: 'Подключение приставки',
                    translate_id: 'menu_1',
                    link: 'index.html' //'popup_new.html'
  }, {
                    name: 'Предпочтения',
                    translate_id: 'menu_29',
                    link: 'app_language.html'
  }, {
                    name: 'Карта не обнаружена',
                    translate_id: 'menu_9',
                    link: 'card_info.html'
  }, {
                    name: 'Инструкции',
                    translate_id: 'menu_25',
                    link: 'index.html', //'popup_new.html'
                    nolink: true
  }]
            }
            else {
                menuTree = [{
                        name: 'Подключение приставки',
                        translate_id: 'menu_1',
                        link: 'index.html' //'popup_new.html'
  }, {
                        name: 'Предпочтения',
                        translate_id: 'menu_29',
                        link: 'app_language.html'
  }, {
                        name: 'Карта не обнаружена',
                        translate_id: 'menu_9',
                        link: 'card_info.html'
  },
        /*  {
              name: 'Найденные видео-ссылки',
              translate_id: 'menu_2',
              link: '/html/popup.html'
            },*/
                    {
                        name: 'Настройки системы',
                        translate_id: 'menu_3',
                        children: [
                            {
                                name: 'Информация о системе',
                                translate_id: 'menu_4',
                                link: 'settings_info.html'
      }, {
                                name: 'Язык',
                                translate_id: 'menu_5',
                                link: 'settings_language.html'
      }, {
                                name: 'Настройка времени',
                                translate_id: 'menu_6',
                                link: 'settings_time.html'
      }, {
                                name: 'Настройка сети',
                                translate_id: 'menu_7',
                                link: 'settings_network.html'
      }, {
                                name: 'Прочие настройки',
                                translate_id: 'menu_8',
                                link: 'settings_others.html'
      }
    ]
        }, {
                        name: 'Спутниковое',
                        translate_id: 'menu_10',
                        children: [
                            {
                                name: 'Проверка сигнала',
                                translate_id: 'menu_31',
                                link: 'tuning_antenna_s.html',
                                children: [
          //{
          //  name: 'Редактировать спутник',
          //  translate_id:'menu_12',
          //  link: '/html/popup_new1.html'
          //},
          //{
          //  name: 'Редактировать транспондер',
          //  translate_id:'menu_13',
          //  link: '/html/popup_new1.html'
          //},
          //{
          //  name: 'Добавить транспондер',
          //  translate_id:'menu_14',
          //  link: '/html/popup_new1.html'
          //},
          //{
          //  name: 'Настройка USALS',
          //  translate_id:'menu_15',
          //  link: '/html/popup_new1.html'
          //}
        ]
      }, {
                                name: 'Наведение антенны',
                                translate_id: 'menu_16',
                                link: 'antenna_pointing.html',
                                children: [
                                    {
                                        name: 'Добавление антенны',
                                        translate_id: 'menu_27',
                                        class: 'hide-me add-dish',
                                        link: 'dish_add.html'
          }]
            }, {
                                name: 'Поиск каналов',
                                translate_id: 'menu_17',
                                link: 'search_channels_s.html'
      }, {
                                name: 'Отчеты по диагностике',
                                translate_id: 'menu_18',
                                link: 'report_generate_s.html'
      }]
        }, {
                        name: 'Эфирное',
                        translate_id: 'menu_28',
                        children: [
                            {
                                name: 'Проверка сигнала',
                                translate_id: 'menu_11',
                                link: 'tuning_antenna_t.html',
                                children: [
          //{
          //  name: 'Редактировать спутник',
          //  translate_id:'menu_12',
          //  link: '/html/popup_new1.html'
          //},
          //{
          //  name: 'Редактировать транспондер',
          //  translate_id:'menu_13',
          //  link: '/html/popup_new1.html'
          //},
          //{
          //  name: 'Добавить транспондер',
          //  translate_id:'menu_14',
          //  link: '/html/popup_new1.html'
          //},
          //{
          //  name: 'Настройка USALS',
          //  translate_id:'menu_15',
          //  link: '/html/popup_new1.html'
          //}
        ]
      }
        /*    , {
                name: 'Наведение антенны',
                translate_id: 'menu_16',
                link: 'antenna_pointing.html',
                children: [
                    {
                        name: 'Добавление антенны',
                        translate_id: 'menu_27',
                        class: 'hide-me add-dish',
                        link: 'dish_add.html'
          }
        ]
      }    */
            , {
                                name: 'Поиск каналов',
                                translate_id: 'menu_17',
                                link: 'search_channels_t.html'
      }, {
                                name: 'Отчеты по диагностике',
                                translate_id: 'menu_18',
                                link: 'report_generate_t.html'
      }]
        }, {
                        name: 'Кабельное',
                        translate_id: 'menu_30',
                        children: [
                            {
                                name: 'Проверка сигнала',
                                translate_id: 'menu_11',
                                link: 'tuning_antenna_c.html',
                                children: [
          //{
          //  name: 'Редактировать спутник',
          //  translate_id:'menu_12',
          //  link: '/html/popup_new1.html'
          //},
          //{
          //  name: 'Редактировать транспондер',
          //  translate_id:'menu_13',
          //  link: '/html/popup_new1.html'
          //},
          //{
          //  name: 'Добавить транспондер',
          //  translate_id:'menu_14',
          //  link: '/html/popup_new1.html'
          //},
          //{
          //  name: 'Настройка USALS',
          //  translate_id:'menu_15',
          //  link: '/html/popup_new1.html'
          //}
        ]
            }, {
                                name: 'Поиск каналов',
                                translate_id: 'menu_17',
                                link: 'search_channels_c.html'
      }, {
                                name: 'Отчеты по диагностике',
                                translate_id: 'menu_18',
                                link: 'report_generate_c.html'
      }]
        }, {
                        name: 'Sat Finder',
                        translate_id: 'menu_31',
                        children: [
                            {
                                name: 'Анализ сигнала',
                                translate_id: 'menu_32',
                                link: 'signal_analysis.html'
      }, {
                                name: 'Форма сигнала',
                                translate_id: 'menu_33',
                                link: 'signal_waveform.html'
      }, {
                                name: 'Список частот L.O.',
                                translate_id: 'menu_34',
                                link: 'lo_frequency_list.html'
      }, {
                                name: 'Settings (APP)',
                                translate_id: 'menu_35',
                                link: 'app_settings.html'
      }]
        }, {
                        name: 'Нет каналов',
                        translate_id: 'menu_19',
                        nolink: true,
                        children: [{
                            name: 'Редактор каналов',
                            translate_id: 'menu_20', // nolink: true,
                            link: 'channel_editor.html'
      }, {
                            name: 'Группы по жанрам',
                            translate_id: 'menu_21',
                            link: 'favorit_groups_editor.html'
                                //    }, {
                                //          name: 'Плейлист',
                                //          translate_id: 'menu_23',
                                //          link: 'channel_playlist.html'
      }]
        }, {
                        name: 'Телегид не загружен',
                        translate_id: 'menu_24',
                        link: 'index.html', //'popup_new.html'
                        nolink: true
        }, {
                        name: 'Отчеты',
                        translate_id: 'menu_26',
                        link: 'report_list.html'
        }, {
                        name: 'Инструкции',
                        translate_id: 'menu_25',
                        link: 'index.html', //'popup_new.html'
                        nolink: true
        }]
            };
            var ul_ = menuCreateUl('menu', menuTree);
            $('.burger-toggle.collapse').append(ul_);
            //console.log(menuTree);
            $('.navbar-toggle').on('touch click', function (event) {
                if ($('.burger-toggle.collapse').hasClass('open')) {
                    $(document).trigger('burger-menu-close');
                }
                else {
                    console.log('small burger');
                    if (localStorage['resiser_ip'] == undefined || localStorage['api_stb'] == 'false') {
                        $('.burger-toggle.collapse').children().remove();
                        menuTree = [{
                            name: 'Подключение приставки',
                            translate_id: 'menu_1',
                            link: 'index.html' //'popup_new.html'
  }, {
                            name: 'Предпочтения',
                            translate_id: 'menu_29',
                            link: 'app_language.html'
  }, {
                            name: 'Инструкции',
                            translate_id: 'menu_25',
                            link: 'index.html', //'popup_new.html'
                            nolink: true
  }]
                        var ul_ = menuCreateUl('menu', menuTree);
                        $('.burger-toggle.collapse').append(ul_);
                        $('a', ul_).each(function (id, el) {
                            if (location.href == $(el).prop('href')) {
                                $(el).parents('.li-menu-item-have-children').addClass('menu-children-open');
                            }
                        });
                    }
                    $(document).trigger('burger-menu-open');
                }
                $('.burger-toggle.collapse').toggleClass('open');
                $('.navbar-toggle').toggleClass('burger-open');
                //---------------------------------------------------
                $('*[data-mlr-text-orig="menu_19"]').addClass('disabled disable nolink');
                $('*[data-mlr-text-orig="menu_19"]').attr('data-mlr-text', "menu_19").text(resolveMLStringId('menu_19')).removeClass('worked');
                //---------------------------------------------------
                $('*[data-mlr-text-orig="menu_9"]').attr('data-mlr-text', "menu_9").text(resolveMLStringId('menu_9')).addClass('nolink');
                $(document).trigger('card-not-detected');
                //---------------------------------------------------
                $('*[data-mlr-text-orig="menu_10"],*[data-mlr-text-orig="menu_30"], *[data-mlr-text-orig="menu_28"]').addClass('disabled disable nolink').removeClass('worked');
                //---------------------------------------------------
                if (localStorage['resiser_ip'] != undefined) check_channels();
            });
            var last_t = {};
            $('.li-menu-item-have-children').on('touch click', function (event) {
                //console.log('2', menuTree);
                if ($(this).find('>.nolink').length > 0) return;
                if ($(event.target).hasClass('li-menu-item-have-children') || $(event.target).parent().hasClass('li-menu-item-have-children')) {
                    if ($(this).hasClass('menu-children-open')) {
                        $(this).removeClass('menu-children-open');
                        event.preventDefault();
                        return false;
                    }
                    if (event.target != last_t) {
                        last_t = event.target;
                        $('.menu-children-open').removeClass('menu-children-open')
                    }
                    $(this).toggleClass('menu-children-open');
                    last_t = event.target;
                    event.preventDefault();
                    return false;
                }
            });
            $('a', ul_).on('click', function (event) {
                //console.log('3', menuTree);
                if ($(this).hasClass('nolink')) {
                    event.preventDefault();
                    return false;
                }
            });
            $('a', ul_).each(function (id, el) {
                if (location.href == $(el).prop('href')) {
                    $(el).parents('.li-menu-item-have-children').addClass('menu-children-open');
                }
            });
        }
        window.menuCreatefromTree = menuCreatefromTree;
        menuCreatefromTree();

        function card_is_detected(is_detected) {
            if (is_detected) {
                $('*[data-mlr-text-orig="menu_9"]').attr('data-mlr-text', "menu_9_1").text(resolveMLStringId('menu_9_1')).removeClass('nolink');
                $(document).trigger('card-detected');
            }
            else {
                $('*[data-mlr-text-orig="menu_9"]').attr('data-mlr-text', "menu_9").text(resolveMLStringId('menu_9')).addClass('nolink');
                $(document).trigger('card-not-detected');
            }
        }
        window.card_is_detected = card_is_detected;
        //=================================================================================
        function check_channels() {
            if (localStorage['resiser_ip'] != undefined) {
                console.log("menu check to hide items", localStorage['resiser_ip']);
                sendComandToResiver('version', 'get', {}, function (jqXHR, textStatus) {
                    //-------------------------------------------------------------------------
                    if (jqXHR.responseText != undefined) {
                        version = JSON.parse(jqXHR.responseText);
                        if (version.channels_exist == 'true') {
                            $('*[data-mlr-text-orig="menu_19"]').removeClass('disabled disable nolink').attr('data-mlr-text', "menu_19_1").text(resolveMLStringId('menu_19_1')).addClass('worked');
                        }
                        /*else {
                            $('*[data-mlr-text-orig="menu_19"]').addClass('disabled disable nolink').attr('data-mlr-text', "menu_19").text(resolveMLStringId('menu_19')).removeClass('worked');
                        };
                        */
                        if (version.version.stb.slice(0, 7) == "SR525HD") {
                            $('*[data-mlr-text-orig="menu_10"],*[data-mlr-text-orig="menu_30"], *[data-mlr-text-orig="menu_28"]').removeClass('disabled disable nolink').addClass('worked');
                        }
                        else if (version.version.stb.slice(0, 7) == "SR508HD") {
                            $('*[data-mlr-text-orig="menu_30"], *[data-mlr-text-orig="menu_28"]').addClass('disabled disable nolink').removeClass('worked');
                            $('*[data-mlr-text-orig="menu_10"]').removeClass('disabled disable nolink').addClass('worked');
                        }
                        else {
                            $('*[data-mlr-text-orig="menu_10"],*[data-mlr-text-orig="menu_30"], *[data-mlr-text-orig="menu_28"]').addClass('disabled disable nolink').removeClass('worked');
                        }
                    }
                    //------------------------------------------------------------------------
                });
            }
        }
        //==============================================================================
        setTimeout(function () {
            setEventListener(function (event) {
                measure = JSON.parse(event.data);
                //console.log('measure menu', measure);
                if (measure.tune_mode == 7 || measure.card_inserted) {
                    //detected = false;
                    if (measure.card_inserted == 'true') detected = true;
                    if (measure.card_inserted == 'false') detected = false;
                    if (card_is_detected) {
                        card_is_detected(detected);
                    }
                }
            });
            // check_channels();
        }, 1000);
    });
})(jQuery);
