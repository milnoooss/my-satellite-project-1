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
        var antenns = {};
        $('#antenna, #antenna_name, #antenna_smeshenie').on('focusin', function (event) {
            $(this).parents('.wrapper-group').addClass('active');
        });
        $('#antenna').on('change', function (event) {
            remove_disabled();
            event.preventDefault();
            return false;
        });
        $('#antenna_name').on('change', function (event) {
            remove_disabled();
            event.preventDefault();
            return false;
        });
        $('#antenna_smeshenie').on('change', function (event) {
            remove_disabled();
            event.preventDefault();
            return false;
        });
        $('#antenna_smeshenie').on('keyup', function (event) {
            v = $(this).val();
            validRegEx = /[0123456789\.]/;
            if (!v[v.length - 1].match(validRegEx)) {
                v = v.substr(0, v.length - 1);
                $(this).val(v)
            }
            event.preventDefault();
            return false;
        });
        get_antenns(function (antenns_) {
            antenns = antenns_;
            console.log(antenns);
            index = parseInt(localStorage['antenns']);
            if (localStorage['antenns'] != undefined) {
                if (index > 0) {
                    $('#antenna').disable_default();
                    $('#antenna').val(antenns.dish_list[parseInt(localStorage['antenns'])].manufacturer);
                }
            }
            $('#antenna_name').val('');
        });
        $('.ip_ok').on('click touch', function (event) {
            if ($(this).parent().find('#antenna').length > 0) {
                $(this).parent().find('.error').removeClass('error');
                pr = $('#antenna').val();
                model = $('#antenna_name').val();
                sm = $('#antenna_smeshenie').val();
                if (pr == undefined || pr == '') {
                    $('#antenna').prev().addClass('error');
                    event.preventDefault();
                    return false;
                }
                if (model == undefined || model == '') {
                    $('#antenna_name').prev().addClass('error');
                    event.preventDefault();
                    return false;
                }
                if (sm == undefined || sm == '') {
                    $('#antenna_smeshenie').prev().addClass('error');
                    event.preventDefault();
                    return false;
                }
                console.log(pr, model, sm);
                added_dish = {
                    dish_list: []
                };
                if (localStorage['added_dish'] != undefined && localStorage['added_dish'] != '') {
                    added_dish = JSON.parse(localStorage['added_dish']);
                }
                m_id = -1;
                console.log(antenns.dish_list.length, antenns);
                for (key in antenns.dish_list) {
                    if (antenns.dish_list[key].manufacturer == pr) {
                        m_id = key;
                        break;
                    }
                }
                console.log(added_dish.dish_list.length, added_dish);
                if (m_id == -1) {
                    for (key in added_dish.dish_list) {
                        if (added_dish.dish_list[key].manufacturer == pr) {
                            m_id = key;
                            break;
                        }
                    }
                }
                if (added_dish.dish_list.length == 0) {
                    i = 0;
                    while (added_dish.dish_list.length < antenns.dish_list.length) {
                        added_dish.dish_list.push({
                            manufacturer: antenns.dish_list[i].manufacturer,
                            model: []
                        });
                        i++;
                    }
                }
                console.log(m_id);
                if (m_id == -1) {
                    m_id = added_dish.dish_list.push({
                        manufacturer: pr,
                        model: [{
                            "name": model,
                            "diametr": 0,
                            "offset": sm,
                            "offset_type": "measured"
            }]
                    }) - 1;
                }
                console.log(m_id, added_dish.dish_list[m_id].model);
                localStorage['added_dish'] = JSON.stringify(added_dish);
                location.href = "antenna_pointing.html";
            }
            //----------------------------------------------------------------
            $('.active').removeClass('active');
            remove_disabled();
            event.preventDefault();
            return false;
        });
        $('.ip_cancel').on('click touch', function (event) {
            $('.active').removeClass('active');
            remove_disabled();
            event.preventDefault();
            return false;
        });

        function setEvent_CFG() {
            var evt_set = sendComandToResiver('commonEvent', 'get', {}, function (jqXHR) {});
        }
        window.setEvent_CFG = setEvent_CFG;
    });
})(jQuery);
