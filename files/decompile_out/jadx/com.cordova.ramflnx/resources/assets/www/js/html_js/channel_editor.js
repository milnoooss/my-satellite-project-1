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
        var returnSATList;
        // stop_event();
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
        $('#favorite-select').on('change', function (event) {
            v = $(this).val();
            //console.log('$(this).val()=v=',v,'v.indexOf("sat-")=',v.indexOf('sat-'),'is_work_visible=',is_work_visible);
            if (v.indexOf('sat-') > -1) {
                console.log("v.replace('sat-','')");
                $("#my_select").val(v.replace('sat-', ''));
                $("#my_select").trigger('change');
                remove_disabled();
                event.preventDefault();
                return false;
            }
            if (v != -1 && v != undefined) {
                is_work_visible = true;
                $('select[name="action"] option[value="1"]').hide();
                $('select[name="action"] option[value="2"]').hide();
                $('select[name="action"] option[value="4"]').hide();
                $('select[name="action"] option[value="5"]').hide();
                $('select[name="action"] option[value="6"]').hide();
                $('select[name="action"] option[value="3"]').show();
                $('.channel-100-wrapper').removeClass('visible-div');
                $('.channel-line').hide();
                $('.favorite-' + v).show().parent().addClass('visible-div');
                // $('.save-and-reload').hide();
                //console.log('move_to_show_hide(false)');
                move_to_show_hide(false);
            }
            else {
                is_work_visible = false;
                $('select[name="action"] option[value="1"]').show();
                $('select[name="action"] option[value="2"]').show();
                $('select[name="action"] option[value="4"]').show();
                $('select[name="action"] option[value="5"]').show();
                $('select[name="action"] option[value="6"]').show();
                $('select[name="action"] option[value="3"]').hide();
                $('.channel-line').show();
                // $('.save-and-reload').show();
                $('.channel-100-wrapper').removeClass('visible-div').eq(0).addClass('visible-div');
                //console.log('move_to_show_hide(true)');
                move_to_show_hide(true);
            }
            clear_global_i();
            //console.log("remove_disabled");
            remove_disabled();
            event.preventDefault();
            return false;
        });
        $("#my_select").on('change', function (event) {
            //console.log('#my_select=v=',$(this).val());
            v = $(this).val();
            if (v != -1 && v != undefined) {
                is_work_visible = true;
                $('.channel-line').hide();
                $('.visible-div').removeClass('visible-div');
                $('.sat-' + v).show().parent().addClass('visible-div');
                // $('#move-to, .move-to-wrapper-text, .move-channels.button, .save-and-reload').hide();
                // console.log('move_to_show_hide(false);');
                move_to_show_hide(false);
                $('select[name="action"] option[value="1"]').hide();
                $('select[name="action"] option[value="3"]').hide();
            }
            else {
                is_work_visible = false;
                $('.channel-100-wrapper').removeClass('visible-div').eq(0).addClass('visible-div');
                $('.channel-line').show();
                // $('#move-to, .move-to-wrapper-text, .move-channels.button, .save-and-reload').show();
                // console.log('move_to_show_hide(true);');
                move_to_show_hide(true);
                $('select[name="action"] option[value="1"]').show();
                $('select[name="action"] option[value="3"]').hide();
            }
            clear_global_i();
            remove_disabled();
            event.preventDefault();
            return false;
        });

        function setEvent_CFG() {
            var evt_set = sendComandToResiver('commonEvent', 'get', {}, function (jqXHR) {
                sendComandToResiver('getConfig', 'get', {}, function (jqXHR) {
                    $('button, input, select').disable();
                    resiverSettings_m = JSON.parse(jqXHR.responseText);
                    resiverSettings_m.favorites.forEach(function (el, id) {
                        //$('.favorites-groups').append('<div class="favorite-row">' +
                        //'<input type="checkbox" class="favorites-input" id="favorite_' + id + '" data-fav_id="'+id+'"><label for="favorite_' + id + '">'+ el.name + '</label></div>');
                        $('.favorites-groups').append('<div class="favorite-row">' + '<input type="radio" class="favorites-input" name="favorite" id="favorite_' + id + '" data-fav_id="' + id + '"><label for="favorite_' + id + '">' + el.name + '</label></div>');
                        $('#favorite-select').append('<option value="' + id + '">' + el.name + '</option>');
                    });
                    sendComandToResiver('returnSATList', 'get', {}, function (jqXHR) {
                        returnSATList = JSON.parse(jqXHR.responseText);
                        // console.log(returnSATList);
                        var sel = $("#my_select");
                        var option;
                        for (var i = 0; i < returnSATList.sat_num; i++) {
                            option = document.createElement('option');
                            option.value = returnSATList.sat_list[i].sat_id;
                            option.innerHTML = returnSATList.sat_list[i].sat_degree.padStart(5, "") + returnSATList.sat_list[i].direction + ' ' + returnSATList.sat_list[i].sat_name;
                            sel.append(option);
                        }
                        sendComandToResiver('channelList', 'get', {}, function (jqXHR) {
                            resiverSettings_ = JSON.parse(jqXHR.responseText);
                            $.extend(true, resiverSettings, resiverSettings_);
                            // console.log(resiverSettings);
                            init_channels(resiverSettings);
                        }, 20000);
                    });
                });
            });
        }
        window.setEvent_CFG = setEvent_CFG;
        var global_i = 0;
        // var global_i2 = 0;
        function init_channels(resiverSettings_to_show) {
            global_i = 0;
            $('#channel_edit').children().remove();
            i = 0;
            fav_groups = [
        0, 0, 0, 0,
        0, 0, 0, 0,
        0, 0, 0, 0,
        0, 0, 0, 0
      ];
            sats = {};
            //if(resiverSettings.channel_list.length<4000) {
            //  i_ = resiverSettings.channel_list.length;
            //  while(i_<4000) {
            //    resiverSettings.channel_list.push({
            //      fav_group_flag:0,
            //      flag: {skip:0},
            //      id: {sat:1},
            //      name: 'test 123 '+i_,
            //      scrambled:0
            //    });
            //    i_++;
            //  }
            //}
            d = document.createElement('div');
            $(d).addClass('clearfix channels-wrapper'); /*.prop('id', 'channel_wrap').attr('id', 'channel_wrap');*/
            $('#channel_edit').append(d);
            for (key in resiverSettings.channel_list) {
                i++;
                is_favorite = '';
                is_playlist = '';
                if (resiverSettings.channel_list[key].fav_group_flag) {
                    for (i_ = 0; i_ < 16; i_++) {
                        if (((1 << i_) & resiverSettings.channel_list[key].fav_group_flag) && resiverSettings.channel_list[key].fav_group_flag > 0) {
                            fav_groups[i_]++;
                            is_favorite = is_favorite + ' favorite-' + i_;
                        }
                    }
                }
                // if(i>1200) continue;
                is_playlist = 'sat-' + resiverSettings.channel_list[key].id.sat;
                //    is_skiped = resiverSettings.channel_list[key].flag.skip == 1 ? 'skiped' : '';
                is_skiped = resiverSettings.channel_list[key].flag.hide == 1 ? 'skiped' : '';
                if (!sats[resiverSettings.channel_list[key].id.sat]) sats[resiverSettings.channel_list[key].id.sat] = 0;
                sats[resiverSettings.channel_list[key].id.sat]++;
                if (i % 101 == 0 || i == 1) {
                    d1 = document.createElement('div');
                    $(d1).addClass('hide-on-load channel-100-wrapper');
                    $(d).append(d1);
                }
                setTimeout(function (is_favorite, is_playlist, is_skiped, key, channel, parent_div, ni) {
                    // console.log(channel.id.sat,returnSATList.sat_list[channel.id.sat]);
                    sat_t = '';
                    sat_ = undefined;
                    for (key2 in resiverSettings_m.settings.satellite_list) {
                        if (channel.id.sat == resiverSettings_m.settings.satellite_list[key2].sat_id) {
                            sat_ = resiverSettings_m.settings.satellite_list[key2];
                            break;
                        }
                    }
                    // sat_ = returnSATList.sat_list[channel.id.sat];
                    if (sat_ != undefined) {
                        sat_d = parseFloat(sat_.sat_degree);
                        if (sat_d % 10 == 0) sat_d = sat_d.toFixed(0);
                        else sat_d = sat_d.toFixed(1);
                        sat_t = sat_d + sat_.direction;
                    }
                    $(parent_div).append('<div class="channel-line list clearfix ' + is_favorite + ' ' + is_playlist + ' ' + is_skiped + '" data-unick-key="' + key
                        /*+ '" data-unick-id="' + channel.id.channel + '"><div class="channel-id">' + i + '</div>' +*/
                        + '" data-unick-id="' + channel.id.channel + '">' + '<div class="channel-nubmers"><div>' + ni + '</div><div>' + sat_t + '</div></div>' + '<div class="channel-name">' + channel.name + '</div><div class="channel-is-scrambled">' + (channel.scrambled ? "$" : "") + '</div><span class="new_index hide-on-load"></span></div>');
                    if (resiverSettings.channel_list.length == key || resiverSettings.channel_list.length - 1 == key) {
                        $('button, input, select').disable(false);
                        // var clusterize = new Clusterize({
                        //   scrollId: 'channel_wrap',
                        //   contentId: 'contentArea'
                        // });
                    }
                }, 10, is_favorite, is_playlist, is_skiped, key, resiverSettings.channel_list[key], d1, i);
            }
            // $('#channel_edit').append(d);
            // $('button, input, select').disable(false);
            $(d).children().eq(0).addClass('visible-div');
            // setTimeout(function(){
            //   $(d).children().hide();
            //   for(i_=0;i_<200;i_++)
            //     $(d).children().eq(i_).show();
            // }, 2000);
            fav_groups.forEach(function (el, id) {
                $('#favorite-select option[value="' + id + '"]').append('<span class="counter"></span>');
                if (el > 0) {
                    $('#favorite-select option[value="' + id + '"] .counter').text('(' + el + ')');
                }
            });
            // console.log(sats);
            keys_ = Object.keys(sats);
            sats__ = [];
            for (key in keys_) {
                for (key2 in returnSATList.sat_list) {
                    if (keys_[key] == returnSATList.sat_list[key2].sat_id) {
                        // console.log(keys_[key], key2);
                        sats__.push(key2);
                    }
                    else {
                        // console.log(keys_[key], 312);
                    }
                }
            }
            sats__ = sats__.reverse();
            sats__.forEach(function (el, id) {
                sat = returnSATList.sat_list[el];
                $('#favorite-select option:first').after('<option value="sat-' + sat.sat_id + '">' + sat.sat_name + '</option>');
            });
        }

        function move_channels(channels_ids, id_to_move) {
            a = [];
            // channels_ids = channels_ids.reverse();
            channels_lines = $('.channel-line');
            channels_ids.forEach(function (el, id) {
                a.push(channels_lines.eq(el).detach());
            });
            a.forEach(function (el, id) {
                el.detach();
            });
            el_before_insert = $('.channel-line').eq(id_to_move);
            a.forEach(function (el, id) {
                el_before_insert.before($(el));
            });
            i_ = 0;
            $('.channel-line').each(function (id, el) {
                $(el).data('unick-key', i_).attr('data-unick-key', i_);
                i_++;
            });
        }

        function clear_global_i() {
            // console.log('clear_global_i +');
            s_c.splice(0, s_c.length);
            global_i = 0;
            channels_selected = $('.channel-line.selected');
            channels_selected.each(function (id, el) {
                $(el).removeAttr('global_i').prop('global_i', '').removeClass('selected').find('.new_index').text('').hide();
                // setTimeout(function(el_){
                //   $(el_).removeAttr('global_i');
                // },100, el);
            });
            $('#channel_edit').trigger('click');
        }
        var pageYOffset_last = 0;
        var delta;
        var is_work_visible = false;

        function clear_is_work_visible() {
            is_work_visible = false;
        }
        $(document).on('scroll', function (event) {
            /* $(document).scrollTop() */
            delta = parseInt(pageYOffset_last - pageYOffset);
            pageYOffset_last = pageYOffset;
            if (!is_work_visible) {
                doc_h = $(document).height();
                el_h = $('.channel-100-wrapper').eq(0).height();
                if (delta > -1) {
                    /* sroll up */
                    // console.log('sroll up', pageYOffset);
                    if (pageYOffset <= 600) {
                        // console.log($('.visible-div:last'));
                        $('.visible-div:first').prev().addClass('visible-div');
                        // $(document).scrollTop($('.visible-div:last').offset().top);
                        if ($('.visible-div').length > 2) {
                            $('.visible-div:last').removeClass('visible-div');
                        }
                    }
                }
                else {
                    /* sroll down */
                    // console.log('sroll down', pageYOffset, doc_h, el_h*0.78, doc_h*0.78, doc_h*1.53, el_h, el_h*0.78*1.5);
                    if (pageYOffset >= el_h * 0.78 && doc_h < el_h * 0.78 * 1.5) {
                        // console.log($('.visible-div:last'));
                        $('.visible-div:last').next().addClass('visible-div');
                        is_work_visible = true;
                        setTimeout(clear_is_work_visible, 500);
                        if ($('.visible-div').length > 2) {
                            $('.visible-div:first').removeClass('visible-div');
                        }
                    }
                    if (pageYOffset >= el_h * 1.53 && doc_h > el_h * 0.78 * 1.5) {
                        $('.visible-div:first').removeClass('visible-div');
                    }
                }
            }
            event.preventDefault();
            return false;
        });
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
                    // if (!$(event.target).hasClass('selected')) {
                    //   $(event.target).addClass('selected');
                    //   // $('.new_index', $(event.target)).show();
                    //   // global_i2++;
                    // } else {
                    //   $(event.target).removeClass('selected');
                    //   // $('.new_index', $(event.target)).hide();
                    //   // global_i2--;
                    // }
                    // if ($(event.target).attr('global_i') == undefined || $(event.target).attr('global_i') == '') {
                    //   $('.new_index', $(event.target)).text(global_i);
                    //   $(event.target).attr('global_i', global_i);
                    //   global_i++;
                    // }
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
                    // if (!$(event.target).parents('.channel-line').hasClass('selected')) {
                    //   $(event.target).parents('.channel-line').addClass('selected');
                    //   $('.new_index', $(event.target).parents('.channel-line')).show();
                    //   global_i2++;
                    // } else {
                    //   $(event.target).parents('.channel-line').removeClass('selected');
                    //   $('.new_index', $(event.target).parents('.channel-line')).hide();
                    //   global_i2--;
                    // }
                    // if ($(event.target).parents('.channel-line').attr('global_i') == undefined || $(event.target).parents('.channel-line').attr('global_i') == '') {
                    //   $('.new_index', $(event.target).parents('.channel-line')).text(global_i);
                    //   $(event.target).parents('.channel-line').attr('global_i', global_i);
                    //   global_i++;
                    // }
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
        $('#move-to').on('keyup', function (event) {
            if (parseInt($(this).val()) < 1) $(this).val(1);
        });

        function move_channels_f() {
            resiverSettings_new = Object.assign({}, resiverSettings);
            var ids = [];
            var id_in_new_array = [];
            var new_arr = [];
            var el;
            var channels_selected = $('.channel-line.selected').each(function (id, el) {
                ids.push($(el).attr('data-unick-id'));
                id_in_new_array[$(el).attr('global_i')] = $(el).attr('data-unick-key');
                data_unick_id = $(el).attr('data-unick-id');
                new_arr[$(el).attr('global_i')] = resiverSettings.channel_list.find(function (el_) {
                    if (data_unick_id == el_.id.channel) return el_;
                    return undefined;
                });
            });
            id_ = $('#move-to').val();
            id_ = id_ == '' ? 0 : (id_ - 1);
            // console.log(new_arr, id_);
            resiverSettings_new.channel_list = Object.assign([], resiverSettings.channel_list);
            resiverSettings_new.channel_list.length = 0;
            i_ = 0;
            resiverSettings.channel_list.forEach(function (el, id) {
                if (i_ == id_) {
                    new_arr.forEach(function (el_) {
                        el_new = Object.assign({}, el_);
                        resiverSettings_new.channel_list.push(el_new);
                        i_++;
                    });
                }
                if (ids.indexOf(el.id.channel) > -1 || ids.indexOf((el.id.channel + '')) > -1) {
                    return false;
                }
                el_new = Object.assign({}, el);
                resiverSettings_new.channel_list.push(el_new);
                i_++;
            });
            resiverSettings.channel_list = resiverSettings_new.channel_list;
            // console.log(resiverSettings);
            // setTimeout(function () {
            move_channels(id_in_new_array, id_);
            // }, 100);
            clear_global_i();
            $('#move-to').val('');
            remove_disabled();
        }
        $('#move-to').on('change blur', function (event) {
            remove_disabled();
        });
        but_ = {};
        var is_del = false;

        function favorite_add_remove() {
            var v_ = [];
            var v = 0;
            $('.favorites-input').each(function (id, el) {
                if ($(el).is(':checked')) {
                    v += 1 << $(el).data('fav_id');
                    v_.push($(el).data('fav_id'));
                }
            });
            // console.log(v_, v);
            var new_arr = [];
            // console.log(channels_selected);
            channels_selected = $('.channel-line.selected').each(function (id, el) {
                if (is_del) {
                    for (i__ = 0; i__ < 16; i__++) $(el).removeClass('favorite-' + i__);
                }
                else {
                    // $('.favorites-input').each(function (id_, el_) {
                    //   $(el).removeClass('favorite-' + $(el_).data('fav_id'));
                    // });
                    for (i__ = 0; i__ < 16; i__++) $(el).removeClass('favorite-' + i__);
                    v_.forEach(function (el_, id_) {
                        $(el).addClass('favorite-' + el_);
                    });
                }
                data_unick_id = $(el).attr('data-unick-id');
                new_arr[$(el).attr('global_i')] = resiverSettings.channel_list.find(function (el_) {
                    if (data_unick_id == el_.id.channel) return el_;
                    return undefined;
                });
            });
            // console.log(channels_selected);
            new_arr.forEach(function (el, id) {
                if (!is_del) {
                    el.fav_group_flag = v;
                }
                else {
                    // el.fav_group_flag = el.fav_group_flag ^ v;
                    el.fav_group_flag = 0;
                }
            });
            // console.log(resiverSettings);
            delete channels_selected;
            clear_global_i();
            $('.favorites-input').prop('checked', false);
            move_to_show_hide(false);
            $('.favorites-input').each(function (id, el) {
                if ($('.favorite-' + $(el).data('fav_id')).length > 0) $('#favorite-select option[value="' + $(el).data('fav_id') + '"] .counter').text('(' + $('.favorite-' + $(el).data('fav_id')).length + ')');
                else $('#favorite-select option[value="' + $(el).data('fav_id') + '"] .counter').text('');
            });
            $('#favorite-select').trigger('change');
            if (!is_del) $(this).dialog("close");
        };
        but_[resolveMLStringId('channel_editor_5_1')] = favorite_add_remove;
        but_[resolveMLStringId('channel_editor_8')] = function () {
            $('.favorites-input').prop('checked', false);
            $(this).dialog("close");
        };
        $('#dialog').dialog({
            autoOpen: false,
            modal: true,
            buttons: but_
        });
        but_2 = {};
        but_2[resolveMLStringId('channel_editor_3_1')] = function () {
            move_channels_f();
            $(this).dialog("close");
        };
        but_2[resolveMLStringId('channel_editor_8')] = function () {
            $(this).dialog("close");
        };
        $('#dialog2').dialog({
            autoOpen: false,
            modal: true,
            buttons: but_2
        });

        function add_to_favorite() {
            is_del = false;
            $('#dialog').dialog("open");
        }

        function remove_from_favorite() {
            is_del = true;
            // $('#dialog').dialog("open");
            favorite_add_remove();
        }

        function skip(event) {
            var new_arr = [];
            channels_selected = $('.channel-line.selected').each(function (id, el) {
                data_unick_id = $(el).attr('data-unick-id');
                new_arr[$(el).attr('global_i')] = resiverSettings.channel_list.find(function (el_) {
                    if (data_unick_id == el_.id.channel) return el_;
                    return undefined;
                });
            }).addClass('skiped');
            new_arr.forEach(function (el, id) {
                el.flag.skip = 1;
                el.flag.hide = 1;
            });
            clear_global_i();
            event.preventDefault();
            return false;
        }

        function unskip(event) {
            var new_arr = [];
            channels_selected = $('.channel-line.selected').each(function (id, el) {
                data_unick_id = $(el).attr('data-unick-id');
                new_arr[$(el).attr('global_i')] = resiverSettings.channel_list.find(function (el_) {
                    if (data_unick_id == el_.id.channel) return el_;
                    return undefined;
                });
            }).removeClass('skiped');
            new_arr.forEach(function (el, id) {
                el.flag.skip = 0;
                el.flag.hide = 0;
            });
            // console.log(resiverSettings);
            clear_global_i();
            event.preventDefault();
            return false;
        }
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
                data_unick_id = $(el).attr('data-unick-id');
                el__ = resiverSettings.channel_list.find(function (el_) {
                    if (data_unick_id == el_.id.channel) return el_;
                    return undefined;
                });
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
                data_unick_id = $(el).attr('data-unick-id');
                el__ = resiverSettings.channel_list.find(function (el_) {
                    if (data_unick_id == el_.id.channel) return el_;
                    return undefined;
                });
                new_name = $('#dialog3 input').eq(id).val();
                el__.name = new_name;
                $('.channel-name', el).text(new_name)
            });
            clear_global_i();
        }
        $('#action').on('change', function (event) {
            switch ($(this).val()) {
            case '1':
                $('#dialog2').dialog("open");
                break;
            case '2':
                add_to_favorite(event);
                break;
            case '3':
                remove_from_favorite(event);
                break;
            case '4':
                skip(event);
                break;
            case '5':
                unskip(event);
                break;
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
            resiverSettings_new = Object.assign({}, resiverSettings);
            resiverSettings_new.channel_list = Object.assign([], resiverSettings_new.channel_list);
            for (key in resiverSettings_new.channel_list) {
                resiverSettings_new.channel_list[key].name = toUnicode(resiverSettings_new.channel_list[key].name);
            }
            json = object_to_json(resiverSettings_new);
            // sendUpdateConfigComandToResiver(json, function (jqXHR) {
            // });
            showUploadProgress();
            sendUpdateConfigComandToResiverWithUpdateProgress(json, function (event) {
                counter++;
                dog = 0;
                event_loaded = event.loaded;
                event_total = event.total;
                localStorage['lastLoaded'] = event_loaded;
                // console.log('Загружено на сервер ' + event.loaded + ' байт из ' + event.total + '=' + (event.loaded * 100 / event.total).toFixed(0) + '%', new Date());
                if (event.loaded >= event.total) {
                    showReloadProgress();
                }
                if (event.total > 0) {
                    localStorage['lastLoadedPr'] = (event.loaded * 100 / event.total).toFixed(0);
                    $('.loader-sc').width((event.loaded * 100 / event.total).toFixed(0) + '%');
                }
            }, function (jqXHR) {});
            event.preventDefault();
            return false;
        });

        function showUploadProgress() {
            $('#degub-wrapper').hide();
            // $('.ip_ok, .ip_cancel').hide();
            $('.loader-sc-text, .loader-bg, .loader-sc, .loader-bg-wrapper').show();
            $('.loader-rl-text').hide();
        }
        var is_reload_show = false;

        function showReloadProgress() {
            if (is_reload_show) return;
            is_reload_show = true;
            $('.loader-rl-text, .loader-bg, .loader-rl, .loader-bg-wrapper').show();
            $('.loader-sc-2-text, .loader-sc-2, .loader-sc-text, .loader-sc').hide();
            $('.loader-rl').width('0px');
            parent_width = $('.loader-rl').parent().width();
            added_width = parent_width * 0.05;
            var int_id = setInterval(function () {
                width = parseFloat($('.loader-rl').width()) + added_width;
                $('.loader-rl').width(width + 'px');
            }, 1000);
            setTimeout(function () {
                clearInterval(int_id);
                //   go_to_connect_page();
                location.reload();
                //location.href = 'index.html';
            }, 20000);
        }
        $('body').css('padding-bottom', $('.move-to').height());
    });
})(jQuery);
