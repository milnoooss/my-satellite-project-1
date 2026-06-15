menu_page = "preferences";
//-----------------------------------------------------------------------
function onDeviceReady() {
    screen.orientation.lock('portrait'); // set to either portrait// start keep awaking
    if (window.plugins && window.plugins.insomnia) {
        window.plugins.insomnia.keepAwake();
    };
    //------------------------------------------------------------------------
    jQuery.fn.animateRotate = function (start, angle, duration, complete) {
        return this.each(function () {
            var $elem = jQuery(this);
            jQuery({
                deg: start
            }).animate({
                deg: angle
            }, {
                duration: duration,
                easing: 'linear',
                step: function (now) {
                    $elem.css({
                        transform: 'rotate(' + now + 'deg)'
                    });
                },
                complete: complete || jQuery.noop
            });
        });
    };
    //---------------------------------------------------------------------
    (function ($) {
        $(function () {
            //start_event_list();
            //-------------------------------------------------------------------
            $('.burger-toggle ul.menu').css('max-height', ($(document).height() - $('#burger_header').height() - 0) + 'px');
            //=============================================================================
            $('#icons-size').val(localStorage['icons']);
            $('#style-menu').val(localStorage['style']);
            $('#app-menu').val(localStorage['app']);
            $('#theme-menu').val(localStorage['theme']);
            $('select').on('change onchange', function (event) {
                localStorage['icons'] = $('#icons-size').val();
                localStorage['style'] = $('#style-menu').val();
                localStorage['app'] = $('#app-menu').val();
                localStorage['theme'] = $('#theme-menu').val();
                $('#mbPOCControlsLangDrop, .icons, .app, .style').removeAttr('disabled').removeClass('disabled-active');
            });
            $('select.app').on('change', function (event) {
                //console.log($('#app-menu').val(), localStorage['app']);
                location.reload();
                return
            });
            //------------getConfig----returnGroupes---------------------------------------
            function setEvent_CFG() {
                if (localStorage['resiser_ip'] != undefined) {
                    var evt_set = sendComandToResiver('commonEvent', 'get', {}, function (jqXHR) {
                        console.log("cfg");
                        var resiverSettings = {};
                        // console.log('getConfig');
                        var box_read = sendComandToResiver('getConfig', 'get', {}, function (jqXHR) {
                            if (jqXHR.responseText == undefined) {
                                // console.log(jqXHR.responseText, "getConfig failed");
                                //   location.reload();
                                return
                            }
                            resiverSettings_ = JSON.parse(jqXHR.responseText);
                            // console.log(resiverSettings_);
                            $.extend(true, resiverSettings, resiverSettings_);
                            // console.log("merge get config", resiverSettings);
                        });
                    });
                }
            }
            window.setEvent_CFG = setEvent_CFG;
        });
    })(jQuery);
}
//---------------------------------------------------
document.addEventListener('deviceready', onDeviceReady, false);
