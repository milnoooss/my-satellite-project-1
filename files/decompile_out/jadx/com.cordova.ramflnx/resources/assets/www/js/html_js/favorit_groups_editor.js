//-----------------------------------------------------------------------
function onDeviceReady() {
    screen.orientation.lock('portrait'); // set to either portrait// start keep awaking
    if (window.plugins && window.plugins.insomnia) {
        window.plugins.insomnia.keepAwake();
    };
}
document.addEventListener('deviceready', onDeviceReady, false);
//------------------------------------------------------------------------
(function ($) {
    $(function () {

        var resiverSettings_m = {};
        var resiverSettings = {};

        function move_to_show_hide(is_show) {
            // console.log('move_to_show_hide', is_show);
            if (is_show) {
                $('.move-to .wrapper-1').show();
                $('.move-to .wrapper-2').hide();
            }
            else {
                $('.move-to .wrapper-1').hide();
                $('.move-to .wrapper-2').show();
            }
        }

        function setEvent_CFG() {
            var evt_set = sendComandToResiver('commonEvent', 'get', {}, function (jqXHR) {
                sendComandToResiver('getConfig', 'get', {}, function (jqXHR) {
                    // $('button, input, select').disable();
                    resiverSettings_m = JSON.parse(jqXHR.responseText);
                    init_channels(resiverSettings_m.favorites);
                });
            });
        }
        window.setEvent_CFG = setEvent_CFG;
        var global_i = 0;
        // var global_i2 = 0;
        function init_channels(favorits) {
            global_i = 0;
            $('#channel_edit').children().remove();
            i = 0;
            d = document.createElement('div');
            $(d).addClass('clearfix channels-wrapper');
            $('#channel_edit').append(d);
            for (key in favorits) {
                i++;
                $(d).append('<div class="channel-line channel-favorite-line clearfix" data-unick-key="' + key + '">' + '<div class="channel-name">' + favorits[key].name + '</div><span class="new_index hide-on-load"></span></div>');
            }
            remove_disabled();
        }

        function clear_global_i() {
            // console.log('clear_global_i +');
            s_c.splice(0, s_c.length);
            global_i = 0;
            channels_selected = $('.channel-line.selected');
            channels_selected.each(function (id, el) {
                $(el).removeAttr('global_i').prop('global_i', '').removeClass('selected').find('.new_index').text('').hide();
            });
            $('#channel_edit').trigger('click');
        }
        var s_c = [];
        $('#channel_edit').on('click touch', function (event) {
            if ($(event.target).parents('.channel-line').length > 0 || $(event.target).hasClass('channel-line')) {
                if ($(event.target).hasClass('channel-line')) {
                    i_ = s_c.indexOf(event.target);
                    if (i_ == -1) {
                        s_c.push(event.target);
                        $(event.target).addClass('selected');
                        $('.new_index', $(event.target)).show();
                    }
                    else {
                        s_c.splice(i_, 1);
                        $(event.target).removeClass('selected');
                        $('.new_index', $(event.target)).hide();
                    }
                }
                else {
                    p_el = $(event.target).parents('.channel-line').eq(0)[0];
                    i_ = s_c.indexOf(p_el);
                    if (i_ == -1) {
                        s_c.push(p_el);
                        $(p_el).addClass('selected');
                        $('.new_index', $(p_el)).show();
                    }
                    else {
                        s_c.splice(i_, 1);
                        $(p_el).removeClass('selected');
                        $('.new_index', $(p_el)).hide();
                    }
                }
            }
            global_i = 0;
            s_c.forEach(function (el, id) {
                $(el).attr('global_i', global_i).find('.new_index').text(++global_i);
            });
            // console.log('s_c.length', s_c.length);
            if (s_c.length > 0) {
                move_to_show_hide(true);
            }
            else {
                move_to_show_hide(false);
            }
            event.preventDefault();
            return false;
        });
        but_3 = {};
        but_3[resolveMLStringId('channel_editor_3_1')] = function () {
            rename_f();
            $(this).dialog("close");
        };
        but_3[resolveMLStringId('channel_editor_8')] = function () {
            $(this).dialog("close");
        };
        $('#dialog3').dialog({
            autoOpen: false,
            modal: true,
            buttons: but_3
        });

        function rename(event) {
            var new_arr = [];
            channels_selected = $('.channel-line.selected').each(function (id, el) {
                data_unick_id = $(el).attr('data-unick-key');
                el__ = resiverSettings_m.favorites[data_unick_id];
                new_arr.push(el__);
            });
            $('#dialog3').children().remove();
            new_arr.forEach(function (el, id) {
                $('#dialog3').append('<div><label>' + el.name + '</label><br><input type="text" value="' + el.name + '"></div>');
            });
            $('#dialog3').dialog("open");
            event.preventDefault();
            return false;
        }

        function rename_f() {
            var new_arr = [];
            channels_selected = $('.channel-line.selected').each(function (id, el) {
                data_unick_id = $(el).attr('data-unick-key');
                // console.log(data_unick_id);
                el__ = resiverSettings_m.favorites[data_unick_id];
                // console.log(el__);
                new_name = $('#dialog3 input').eq(id).val();
                // console.log(new_name);
                el__.name = new_name;
                $('.channel-name', el).text(new_name)
            });
            // console.log(resiverSettings_m.favorites);
            clear_global_i();
        }
        $('#action').on('change', function (event) {
            switch ($(this).val()) {
            case '6':
                rename(event);
                break;
            }
            $('#action').val('-1');
            remove_disabled();
        });
        $('.save-and-reload ').on('click', function (event) {
            $('#row_content').show();
            $('button, input, select').disable();
            resiverSettings_new = {};
            resiverSettings_new.favorites = [];
            for (key in resiverSettings_m.favorites) {
                resiverSettings_new.favorites[key] = Object.assign({}, resiverSettings_m.favorites[key]);
            }
            for (key in resiverSettings_new.favorites) {
                resiverSettings_new.favorites[key].name = toUnicode(resiverSettings_new.favorites[key].name);
            }
            // console.log(resiverSettings_new);
            json = object_to_json(resiverSettings_new);
            sendUpdateConfigComandToResiver(json, function (jqXHR) {
                // console.log(jqXHR);
                if (jqXHR.responseJSON.ret_code == 'NO_ERR') $('button, input, select').disable(false);
            });
            event.preventDefault();
            return false;
        });
        setTimeout(function () {
            $('body').css('padding-bottom', $('.move-to').height());
        }, 1000);
    });
})(jQuery);
