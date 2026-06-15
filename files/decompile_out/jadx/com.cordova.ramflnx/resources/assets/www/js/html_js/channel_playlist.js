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
        var resiverSettings = {};


        sendComandToResiver('getConfig', 'get', {}, function (jqXHR) {
            resiverSettings_ = JSON.parse(jqXHR.responseText);
            // console.log(resiverSettings_);
            $.extend(true, resiverSettings, resiverSettings_);
            // console.log(resiverSettings);
            sendComandToResiver('returnGroupes', 'get', {}, function (jqXHR) {
                js_ = JSON.parse(jqXHR.responseText);
                // console.log(js_);
                js_.groupes.forEach(function (el, id) {
                    if (el[0][0] == '.') el[0] = el[0].substring(1, el[0].length);
                    $('#play-list').append('<option value="' + el[1] + '">' + el[0] + '</option>');
                });
                $('#play-list').trigger('change');
            });
        });
        $('#play-list').on('change', function (event) {
            $('#playlist-wrapper').children().remove();
            channels_is_exists($(this).val());
        });
        var channels_sorted_file;
        channels_sorted_file = satposonid;
        /*  load_satpos_onid_config(function (jqXHR) {

            channels_sorted_file = JSON.parse(jqXHR.responseText);
            // console.log(channels_sorted_file);

          });*/
        var lines = [];

        function channels_is_exists(link) {
            if (link != '' && link != undefined) {
                u_ = url_to_resiver() + "stream/" + link;
                var oReq = new XMLHttpRequest();
                oReq.open("GET", u_, true);
                oReq.responseType = "arraybuffer";
                oReq.onload = function (oEvent) {
                    var arrayBuffer = oReq.response; // Note: not oReq.responseText
                    if (arrayBuffer) {
                        var groups_displayed_position = {};
                        var decoder = new TextDecoder("windows-1251");
                        text = decoder.decode(new Uint8Array(arrayBuffer));
                        // console.log(text);
                        lines = text.split(/[\r\n]/);
                        sat_pos_id = 0;
                        onid_id = 0;
                        sid_id = 0;
                        line_zero = lines[0];
                        keysVals = line_zero.split(/ /);
                        keysVals.forEach(function (el, id) {
                            // console.log(el);
                            vals = el.split(/[=,]/);
                            // console.log(vals);
                            if (vals) {
                                key = vals[0];
                                val = vals[1];
                                // console.log(key,val);
                                if (key == 'note') {
                                    val = val.replace(/"/g, '');
                                    // console.log(val);
                                    val_ = val.split('/');
                                    val_.forEach(function (el_, id_) {
                                        // console.log(el_);
                                        if (el_ == 'sat_pos') sat_pos_id = id_;
                                        if (el_ == 'onid') onid_id = id_;
                                        if (el_ == 'sid') sid_id = id_;
                                    });
                                }
                            }
                        });
                        var groups_infos = {
                            others: {
                                sort: -1,
                                lines: []
                            }
                        };
                        for (var i in lines) {
                            var line = lines[i];
                            if (/^#EXTINF/.test(line)) {
                                i_ = parseInt(i);
                                next_line = lines[(i_ + 1)];
                                if (!next_line) {
                                    // console.error('error on line', i, (i_ + 1));
                                    continue;
                                }
                                next_line_split = next_line.replace(/\/\//, '').split('/');
                                next_line_sat_pos = next_line_split[sat_pos_id];
                                next_line_onid = parseInt(next_line_split[onid_id]);
                                next_line_sid = parseInt(next_line_split[sid_id]);
                                // next_line_sat_pos = '850e';
                                // next_line_onid = 1;
                                // next_line_sid = 110;
                                //console.log(
                                //   next_line_split,
                                //   next_line_sat_pos,
                                //   next_line_onid,
                                //   next_line_sid
                                //);
                                added_group = '';
                                changed_logo = '';
                                channels_sorted_file.dish_list.forEach(function (el, id) {
                                    //   console.log(el, id);
                                    for (var n = 0; n < el.onids.length; n++) {
                                        // console.log(el.onids[n], el.sat_pos, next_line_sat_pos, el.onids[n].onid, next_line_onid);
                                        if (el.sat_pos == next_line_sat_pos && el.onids[n].onid == next_line_onid) {
                                            for (key in el.onids[n].groups) {
                                                // console.log(el.onids[n].groups[key].sids.indexOf(next_line_sid), el.onids[n].groups[key].sids);
                                                if (el.onids[n].groups[key].sids.indexOf(next_line_sid) > -1) {
                                                    groups_displayed_position[el.onids[n].groups[key]['group-title']] = key;
                                                    if (groups_infos[el.onids[n].groups[key]['group-title']] == undefined) {
                                                        groups_infos[el.onids[n].groups[key]['group-title']] = {
                                                            sort: key,
                                                            lines: []
                                                        };
                                                    }
                                                    groups_infos[el.onids[n].groups[key]['group-title']].lines.push(i_);
                                                    groups_infos[el.onids[n].groups[key]['group-title']].lines.push((i_ + 1));
                                                    added_group = 'group-title="' + el.onids[n].groups[key]['group-title'] + '"';
                                                }
                                            }
                                            for (key in el.onids[n].picons) {
                                                if (el.onids[n].picons[key].sid == next_line_sid) {
                                                    //     console.log(el.onids[n].picons[key].sid, next_line_sid, el.onids[n].picons[key].file_name);
                                                    changed_logo = 'tvg-logo="' + el.onids[n]['tvg-logo-path'] + '/' + el.onids[n].picons[key].file_name + '"';
                                                }
                                            }
                                        }
                                    }
                                });
                                //lines[i] += added_group;
                                have_groups = false;
                                last_group = '';
                                keysVals = line.split(/ (?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)/);
                                // console.log(keysVals, line);
                                keysVals.forEach(function (el, id) {
                                    // console.log(el);
                                    vals = el.split(/[=,]/);
                                    // console.log(vals);
                                    if (vals) {
                                        key = vals[0];
                                        val = vals[1];
                                        if (key == 'tvg-logo') {
                                            if (val) val = val.replace(/"/, '');
                                            // if(changed_logo)
                                            // console.log(key, val, vals, el, changed_logo);
                                            if (changed_logo != '') {
                                                // console.log(el[el.length-1],el[el.length-1]==',', lines[i]);
                                                if (el[el.length - 1] == ',') changed_logo = changed_logo + ',';
                                                lines[i] = lines[i].replace(el, changed_logo);
                                            }
                                        }
                                        if (key == 'group-title') {
                                            have_groups = true;
                                            // console.log(key, val, vals, el, added_group);
                                            if (added_group != '') lines[i] = lines[i].replace(el, added_group);
                                            last_group = el;
                                        }
                                    }
                                });
                                // console.log(lines[i]);
                                if (added_group != '' && !have_groups) {
                                    //console.log(lines[i]);
                                    a_ = lines[i].split(' ');
                                    // console.log(a_);
                                    a_.splice(1, 0, added_group);
                                    // console.log(a_);
                                    lines[i] = a_.join(' ');
                                    // console.log(lines[i]);
                                }
                                if (added_group == '' && !have_groups) {
                                    groups_infos['others'].lines.push(i_);
                                    groups_infos['others'].lines.push((i_ + 1));
                                }
                                // console.log(lines[i]);
                            }
                            // lines[i] += "\r\n";
                        }
                        // console.log(groups_infos);
                        lines_new = [];
                        lines_new.push(lines[0]);
                        lines_new.push(lines[1]);
                        k_l = Object.keys(groups_infos).length;
                        groups_infos['others'].sort = (k_l - 1);
                        for (var i = 0; i < k_l; i++) {
                            for (key in groups_infos) {
                                if (groups_infos[key].sort == i) {
                                    groups_infos[key].lines.forEach(function (el, id) {
                                        lines_new.push(lines[el]);
                                    });
                                }
                            }
                        }
                        // console.log(lines, lines_new);
                        // console.log(lines_new);
                        lines = lines_new;
                        $('.download-wrapper').show();
                        $('.download-button').text(link.replace(/^\./, '').replace(/_ID_\d+/, ''));
                        play_list_show(lines, groups_displayed_position);
                    }
                };
                oReq.send(null);
            }
        }

        function play_list_show(play_list, channels_groups_positions) {
            var groups_channels = [[]];
            var others = [];
            var groups = [resolveMLStringId('js_translate_4')];
            $('#playlist-wrapper').children().remove();
            for (var i in play_list) {
                i_ = parseInt(i);
                i_ += 1;
                next_line = lines[i_];
                var has_group = false,
                    group_id = 0;
                var line = lines[i];
                if (/^#EXTINF/.test(line)) {
                    keysVals = line.split(/ (?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)/);
                    //console.log(keysVals, line);
                    keysVals.forEach(function (el, id) {
                        // console.log(el);
                        vals = el.split(/[=,]/);
                        // console.log(vals);
                        if (vals) {
                            key = vals[0];
                            val = vals[1];
                            if (key == 'group-title') {
                                // console.log(key, val, vals, el, added_group);
                                val = val.replace(/"/g, '');
                                ind_ = groups.indexOf(val);
                                //console.log(val, ind_);
                                if (ind_ == -1) {
                                    group_id = groups.push(val);
                                    group_id = group_id - 1;
                                    has_group = true;
                                }
                                else {
                                    has_group = true;
                                    group_id = ind_;
                                }
                            }
                        }
                    });
                    // console.log(has_group, group_id);
                    if (!has_group) {
                        group_id = 0;
                    }
                    channel_title = line.split(',');
                    channel_title = channel_title[channel_title.length - 1];
                    if (groups_channels[group_id] == undefined) groups_channels[group_id] = [];
                    if (group_id != 0) {
                        groups_channels[0].push({
                            title: channel_title.trim(),
                            url: next_line
                        });
                    }
                    else {
                        others.push({
                            title: channel_title.trim(),
                            url: next_line
                        });
                    }
                    groups_channels[group_id].push({
                        title: channel_title.trim(),
                        url: next_line
                    });
                }
            }
            //------- html тесты------------------------------------------------
            /*
                <div id="tabs">
                  <ul>
                  <li><a href="#tabs-1">Nunc tincidunt</a></li>
                  <li><a href="#tabs-2">Proin dolor</a></li>
                  <li><a href="#tabs-3">Aenean lacinia</a></li>
                  </ul>
                  <div id="tabs-1">
                  </div>
                  <div id="tabs-2">
                  </div>
                  <div id="tabs-3">
                  </div>
                  </div>
                  */
            // console.log(groups_channels, groups, channels_groups_positions);
            //--------вкладки---------------------------------------------
            for (key in channels_groups_positions) channels_groups_positions[key] = parseInt(channels_groups_positions[key]) + 1;
            channels_groups_positions[resolveMLStringId('js_translate_4')] = 0;
            if (groups.length > 1) {
                channels_groups_positions[resolveMLStringId('js_translate_5')] = Object.keys(channels_groups_positions).length;
            }
            if (groups.length > 1) {
                groups.push(resolveMLStringId('js_translate_5'));
                groups_channels.push(others);
            }
            show_arr = [];
            for (key in channels_groups_positions) {
                show_arr[channels_groups_positions[key]] = {
                    k: key,
                    id: groups.indexOf(key)
                };
            }
            div = document.createElement('div');
            $(div).prop('id', 'tabs').attr('id', 'tabs');
            div___ = document.createElement('div');
            $(div___).text(resolveMLStringId('js_translate_6'));
            ul = '<select id="headers" class="slider-nav form-select">';
            for (i in show_arr) {
                ul += '<option value="' + show_arr[i].id + '">' + show_arr[i].k + '</option>';
            }
            ul += '</select>';
            $(div).append(ul);
            div_ = document.createElement('div');
            $(div_).prop('id', 'slides').attr('id', 'slides').addClass('slider-for');
            for (i in groups) {
                var div__ = document.createElement('div');
                $(div__).prop('id', 'tabs-' + i).attr('id', 'tabs-' + i).addClass('hide-me');
                for (j in groups_channels[i]) {
                    $(div__).append('<div class="channel-line clearfix" channel-url="' + groups_channels[i][j].url + '">' + '<div class="channel-name">' + groups_channels[i][j].title.replace('*', '') + '</div><div class="channel-is-scrambled">' + (groups_channels[i][j].title.indexOf('*') > -1 ? "$" : "") + '</div></div>');
                }
                $(div_).append(div__);
            }
            $(div).append(div_);
            $('#playlist-wrapper').append(div);
            $('#tabs-0').removeClass('hide-me');
            $('#headers').on('change', function (event) {
                $('#slides').children().addClass('hide-me');
                $('#tabs-' + $(this).val()).removeClass('hide-me');
            });
            //---------слайдер--------------------------------------------------
            /*
            for (key in channels_groups_positions) channels_groups_positions[key] = parseInt(channels_groups_positions[key]) + 1;
            channels_groups_positions[resolveMLStringId('js_translate_4')] = 0;
            if (groups.length > 1) {
                channels_groups_positions[resolveMLStringId('js_translate_5')] = Object.keys(channels_groups_positions).length;
            }
            // console.log(groups_channels, groups, channels_groups_positions);
            if (groups.length > 1) {
                groups.push(resolveMLStringId('js_translate_5'));
                groups_channels.push(others);
            }
            show_arr = [];
            for (key in channels_groups_positions) {
                show_arr[channels_groups_positions[key]] = {
                    k: key,
                    id: groups.indexOf(key)
                };
            }
            // console.log(show_arr);
            div = document.createElement('div');
            $(div).prop('id', 'tabs').attr('id', 'tabs');
            ul = '<ul>';
            for (i in groups) {
                ul += '<li><a href="#tabs-' + i + '">' + groups[i] + '</a></li>';
            }
            ul += '</ul>';
            $(div).append(ul);
            for (i in groups_channels) {
                div_ = document.createElement('div');
                $(div_).prop('id', 'tabs-' + i).attr('id', 'tabs-' + i);
                for (j in groups_channels[i]) {
                    $(div_).append('<div class="channel-line clearfix" channel-url="' + groups_channels[i][j].url + '">' + '<div class="channel-name">' + groups_channels[i][j].title.replace('*', '') + '</div><div class="channel-is-scrambled">' + (groups_channels[i][j].title.indexOf('*') > -1 ? "$" : "") + '</div></div>');
                }
                $(div).append(div_);
            }
            $('#playlist-wrapper').append(div);
            $('#tabs').tabs();.
            */
            //------------------------------------------------------------------
        }
        $('.download-button').on('click touch', function (event) {
            if (lines.length > 0) {
                //-------------------------------------------------------
                console.log('File plugin');
                dataObj = new Blob([lines.join("\r\n")], {
                    //     dataObj = new Blob(["text word"], {
                    type: 'text/plain' //'text/html'
                });
                //     var path = "file:///storage/emulated/0/Download/Telekarta_icons"
                var path = "file:///storage/emulated/0/Download/RAMF/Playlists";
                var filename = $('.button.download-button').text();
                if (filename.indexOf(".", 0) == 0) filename = filename.slice(1);
                filename = filename.replace('_', '-');
                console.log(path + "/" + filename);
                //-----------------------------------------------
                function writeFile(fileEntry, dataObj) {
                    // Create a FileWriter object for our FileEntry
                    fileEntry.createWriter(function (fileWriter) {
                        fileWriter.onwriteend = function () {
                            console.log("Successful file write...");
                            sound = "images/passed.wav";
                            beep();
                            //    readFile(fileEntry);
                        };
                        fileWriter.onerror = function (e) {
                            sound = "images/kick.wav";
                            beep();
                            console.log("Failed file write: " + e.toString());
                        };
                        fileWriter.write(dataObj);
                    });
                }

                function createFile(dirEntry, fileName, isAppend) {
                    // Creates a new file or returns the file if it already exists.
                    dirEntry.getFile(fileName, {
                        create: true,
                        exclusive: false
                    }, function (fileEntry) {
                        console.log("create file: " + fileEntry.fullPath);
                        writeFile(fileEntry, dataObj, isAppend);
                    }, function (e) {
                        sound = "images/kick.wav";
                        beep();
                        console.log("Failed file create: ")
                        console.log(JSON.stringify(e));
                    });
                }
                //--------------------------------------------------
                /*
                var onErrorGetDir;

                function createDirectory(rootDirEntry) {
                    rootDirEntry.getDirectory('Download', {
                        create: true
                    }, function (dirEntry) {
                        dirEntry.getDirectory('RAMF', {
                            create: true
                        }, function (subDirEntry) {
                            createFile(subDirEntry, filename);
                        }, onErrorGetDir);
                    }, onErrorGetDir);
                }
                */
                //--------------------------------------------------
                window.resolveLocalFileSystemURL(path, function (dirEntry) {
                    console.log('file system open: ' + dirEntry.name, dirEntry.nativeURL);
                    createFile(dirEntry, filename, false);
                    //createDirectory(dirEntry)
                }, function (e) {
                    sound = "images/kick.wav";
                    beep();
                    console.log("Failed filesystem load: ");
                    console.log(JSON.stringify(e));
                });
                //---------------------------------------------------------
            }
            event.preventDefault();
            return false;
        });
        //---------------------------------------------------------------
        $('select').on('change', function () {
            remove_disabled();
        });
        // var i___ = 0;
        // $('#burger_header').on('click touch', function(event){
        //   if(i___==0)
        //     tpListSelected({});
        //   else
        //     location.reload();
        //   i___++;
        // });
        burger_menu_open_work(false);
    });
})(jQuery);
