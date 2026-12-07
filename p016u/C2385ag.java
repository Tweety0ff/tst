package p016u;

import androidx.core.app.NotificationCompat;
import com.appsflyer.attribution.RequestError;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ActionBroadcastReceiver;
import com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity;
import com.supercell.p009id.scid_plugin.platform_interface.SharedDataContentProvider;
import com.supercell.titan.ApplicationUtilBase;
import com.supercell.titan.NativeDialogManager;
import com.supercell.titan.TimeAlarm;
import io.flutter.Build;
import io.flutter.plugin.editing.FlutterTextUtils;
import okhttp3.HttpUrl;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.p015ws.WebSocketProtocol;

/* JADX INFO: renamed from: u.ag */
/* JADX INFO: loaded from: classes2.dex */
public class C2385ag {
    /* JADX INFO: renamed from: a */
    public static String m13297a(int i) {
        switch (i) {
            case 0:
                return ": ";
            case 1:
                return "function(params = '') { return bridge.postMessage(\"";
            case 2:
                return "\", params); }";
            case 3:
                return ",";
            case 4:
                return ": ";
            case 5:
                return ",";
            case 6:
                return "about:blank";
            case 7:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 8:
                return "UTF-8";
            case 9:
                return "power";
            case 10:
                return "unknown";
            case 11:
                return "shutdown";
            case 12:
                return "emergency";
            case FlutterTextUtils.CARRIAGE_RETURN /* 13 */:
                return "critical";
            case 14:
                return "severe";
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                return "moderate";
            case 16:
                return "light";
            case 17:
                return "none";
            case 18:
                return "not available";
            case 19:
                return "power";
            case 20:
                return "power";
            case Build.API_LEVELS.API_21 /* 21 */:
                return "QUAGO_APP_TOKEN";
            case Build.API_LEVELS.API_22 /* 22 */:
                return "PlayerId";
            case Build.API_LEVELS.API_23 /* 23 */:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 24:
                return "android.media.property.OUTPUT_SAMPLE_RATE";
            case Build.API_LEVELS.API_25 /* 25 */:
                return "android.media.property.OUTPUT_FRAMES_PER_BUFFER";
            case Build.API_LEVELS.API_26 /* 26 */:
                return "android.media.VOLUME_CHANGED_ACTION";
            case 27:
                return "android.intent.action.HEADSET_PLUG";
            case 28:
                return "android.media.AUDIO_BECOMING_NOISY";
            case Build.API_LEVELS.API_29 /* 29 */:
                return "notification";
            case Build.API_LEVELS.API_30 /* 30 */:
                return "ic_notification";
            case Build.API_LEVELS.API_31 /* 31 */:
                return "drawable";
            case 32:
                return "message";
            case Build.API_LEVELS.API_33 /* 33 */:
                return "conversationId";
            case Build.API_LEVELS.API_34 /* 34 */:
                return "text";
            case 35:
                return "name";
            case Build.API_LEVELS.API_36 /* 36 */:
                return "zendesk";
            case 37:
                return "android.intent.action.VIEW";
            case 38:
                return "zendesk_default";
            case 39:
                return ",";
            case RequestError.NETWORK_FAILURE /* 40 */:
                return "[";
            case RequestError.NO_DEV_KEY /* 41 */:
                return "]";
            case 42:
                return "\n\t\t\t\t{\n\t\t\t\t\t\"templateId\": \"";
            case 43:
                return "\",\n\t\t\t\t\t\"status\": ";
            case 44:
                return ",\n\t\t\t\t\t\"isEssential\": ";
            case 45:
                return ",\n\t\t\t\t\t\"version\": \"";
            case 46:
                return "\"\n\t\t\t\t}\n\t\t\t";
            case 47:
                return "Not ready at getConsentOrShowDialog(). Reason: ";
            case 48:
                return "UsercentricsSDK";
            case 49:
                return "Error clearing Usercentrics user session. Reason: ";
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                return "UsercentricsSDK";
            case 51:
                return "Usercentrics is still initializing. Please, check if you are trying to show the UI before the `isReady` was invoked.";
            case 52:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 53:
                return "Not ready at showDialog(). Reason: ";
            case 54:
                return "UsercentricsSDK";
            case 55:
                return "notification";
            case 56:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 57:
                return "drawable";
            case 58:
                return "ic_notification";
            case 59:
                return TimeAlarm.NOTIFICATION_TITLE;
            case 60:
                return "msg";
            case 61:
                return "source";
            case 62:
                return TimeAlarm.NOTIFICATION_CHRONOS_ID;
            case 63:
                return TimeAlarm.NOTIFICATION_UNIQUE_ID;
            case 64:
                return TimeAlarm.NOTIFICATION_GAME_ID;
            case 65:
                return TimeAlarm.NOTIFICATION_EXTRA_DATA;
            case 66:
                return TimeAlarm.NOTIFICATION_USER_ID;
            case 67:
                return TimeAlarm.NOTIFICATION_CHANNEL_ID;
            case 68:
                return TimeAlarm.NOTIFICATION_IMAGE_URL;
            case 69:
                return TimeAlarm.NOTIFICATION_ICON_RESOURCE_NAME;
            case 70:
                return TimeAlarm.DEFAULT_CHANNEL_ID;
            case 71:
                return "http://";
            case 72:
                return "https://";
            case 73:
                return "file://";
            case 74:
                return "GET";
            case 75:
                return "Could not download image from ";
            case 76:
                return ". Error: ";
            case 77:
                return "TimeAlarm";
            case 78:
                return "ic_icon";
            case 79:
                return "res/";
            case 80:
                return "\\.wav";
            case 81:
                return "\\.ogg";
            case 82:
                return "\\.caf";
            case 83:
                return ".assetprovider";
            case 84:
                return "content://";
            case 85:
                return "/";
            case 86:
                return "app_name";
            case 87:
                return "string";
            case 88:
                return TimeAlarm.NOTIFICATION_TITLE;
            case 89:
                return "msg";
            case 90:
                return TimeAlarm.NOTIFICATION_SOUND;
            case 91:
                return TimeAlarm.NOTIFICATION_ID;
            case 92:
                return TimeAlarm.NOTIFICATION_USER_ID;
            case 93:
                return TimeAlarm.NOTIFICATION_UNIQUE_ID;
            case 94:
                return TimeAlarm.NOTIFICATION_EXTRA_DATA;
            case 95:
                return TimeAlarm.NOTIFICATION_IMAGE_URL;
            case 96:
                return TimeAlarm.NOTIFICATION_CHANNEL_ID;
            case 97:
                return TimeAlarm.NOTIFICATION_CHANNEL_NAME;
            case 98:
                return TimeAlarm.NOTIFICATION_CHANNEL_DESCRIPTION;
            case 99:
                return TimeAlarm.NOTIFICATION_COLOR;
            case 100:
                return TimeAlarm.NOTIFICATION_ICON_RESOURCE_NAME;
            case ChromeCustomTabsActivity.NO_HISTORY_CHROME_CUSTOM_TAB_REQUEST_CODE /* 101 */:
                return "source";
            case 102:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 103:
                return "fldsjfodasjifudslfjdsaofshaufihadsf";
            case 104:
                return "SHA-256";
            case 105:
                return "UTF-8";
            case 106:
                return "AES/CBC/PKCS5Padding";
            case 107:
                return "UTF-8";
            case 108:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 109:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 110:
                return "SecurePreferences";
            case 111:
                return "UTF-8";
            case 112:
                return "Unable to create String from decrypted value";
            case 113:
                return "SecurePreferences.decrypt Unable to decrypt value";
            case 114:
                return "SecurePreferences.decrypt Base64.decode fail";
            case 115:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 116:
                return "UTF-8";
            case 117:
                return "UTF-8";
            case 118:
                return "UTF-8";
            case 119:
                return "messageHandler";
            case 120:
                return "Webview creation failed with exception ";
            case 121:
                return "TitanWebView";
            case 122:
                return "DOCUMENT_START_SCRIPT";
            case 123:
                return "*";
            case 124:
                return "UTF-8";
            case 125:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 127:
                return "drawable";
            case 128:
                return "PreferencesBackupAgent.onCreate";
            case 129:
                return "PreferencesBackupAgent";
            case 130:
                return ApplicationUtilBase.PREFERENCES_OLD;
            case 131:
                return ApplicationUtilBase.PREFERENCES_NEW;
            case 132:
                return "app_prefs";
            case 133:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 134:
                return "onError(%d)";
            case 135:
                return "PurchaseManagerGoogle";
            case 136:
                return "buyProductImplementation when billingInitResult != OK";
            case 137:
                return "PurchaseManagerGoogle";
            case 138:
                return "buyProductImplementation: cannot find ProductDetails";
            case 139:
                return "ProductDetails is required for constructing ProductDetailsParams.";
            case 140:
                return "ProductDetailsParams cannot be null.";
            case 141:
                return "packageName";
            case 142:
                return "Please provide Old SKU purchase information(token/id) or original external transaction id, not both.";
            case 143:
                return "Details of the products must be provided.";
            case 144:
                return "Purchase token must be set";
            case 145:
                return "PurchaseManagerGoogle";
            case 146:
                return "Finishing unknown transaction";
            case 147:
                return "updateDetailsImplementation() when billingInitResult.getResponseCode() ==";
            case 148:
                return "PurchaseManagerGoogle";
            case 149:
                return "No Billing service available";
            case 150:
                return "first_party";
            case 151:
                return "Product type must be provided.";
            case ModuleDescriptor.MODULE_VERSION /* 152 */:
                return "Product id must be provided.";
            case 153:
                return "Serialized doc id must be provided for first party products.";
            case 154:
                return "play_pass_subs";
            case 155:
                return "All products should be of the same product type.";
            case 156:
                return "Product list cannot be empty.";
            case 157:
                return "Product list must be set to a non empty list.";
            case 158:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 159:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 160:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 161:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 162:
                return "FirebaseService";
            case 163:
                return "Firebase not initialized";
            case 164:
                return "Player didn't grant push notification permission";
            case 165:
                return "titan_push_prefs";
            case 166:
                return "push_permission_requested";
            case 167:
                return "android.permission.POST_NOTIFICATIONS";
            case 168:
                return "titan_push_prefs";
            case 169:
                return "push_permission_requested";
            case 170:
                return "android.permission.POST_NOTIFICATIONS";
            case 171:
                return "android.permission.POST_NOTIFICATIONS";
            case 172:
                return "from";
            case 173:
                return FirebaseAnalytics.Param.ORIGIN;
            case 174:
                return "helpshift";
            case 175:
                return "FirebaseService";
            case 176:
                return "Cannot handle Helpshift push message, GameApp instance is null";
            case 177:
                return "com.supercell.titan.braze.BrazeKt";
            case 178:
                return "tryConsumePushNotification";
            case 179:
                return "fcmV1Message";
            case 180:
                return "message";
            case 181:
                return SharedDataContentProvider.BASE_PATH;
            case 182:
                return "notification";
            case 183:
                return TimeAlarm.NOTIFICATION_TITLE;
            case 184:
                return "body";
            case 185:
                return TimeAlarm.NOTIFICATION_USER_ID;
            case 186:
                return TimeAlarm.NOTIFICATION_CHANNEL_ID;
            case 187:
                return TimeAlarm.NOTIFICATION_CHANNEL_NAME;
            case 188:
                return TimeAlarm.NOTIFICATION_CHANNEL_DESCRIPTION;
            case 189:
                return TimeAlarm.NOTIFICATION_IMAGE_URL;
            case 190:
                return TimeAlarm.NOTIFICATION_COLOR;
            case 191:
                return TimeAlarm.NOTIFICATION_ICON_RESOURCE_NAME;
            case 192:
                return TimeAlarm.NOTIFICATION_CHRONOS_ID;
            case 193:
                return TimeAlarm.NOTIFICATION_UNIQUE_ID;
            case 194:
                return TimeAlarm.NOTIFICATION_GAME_ID;
            case 195:
                return "source";
            case 196:
                return NotificationCompat.CATEGORY_SOCIAL;
            case 197:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 198:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 199:
                return "TitanApplication";
            case 200:
                return "fmod";
            case 201:
                return "fmodL";
            case 202:
                return "UnsatisfiedLinkError loading fmod";
            case 203:
                return "UnsatisfiedLinkError loading fmodL";
            case 204:
                return "g";
            case 205:
                return "UnsatisfiedLinkError libg";
            case 206:
                return ".onCreate";
            case 207:
                return "WARNING: ";
            case 208:
                return "NativeHTTPConnection";
            case 209:
                return "NativeHTTPConnection.copyFile";
            case 210:
                return "charset";
            case 211:
                return "utf-8";
            case 212:
                return "Connection";
            case 213:
                return "close";
            case 214:
                return "POST";
            case 215:
                return "Content-Type";
            case 216:
                return "application/x-www-form-urlencoded";
            case 217:
                return "GET";
            case 218:
                return "SHA-1";
            case 219:
                return "download";
            case 220:
                return ".tmp";
            case 221:
                return "NativeHTTPConnection";
            case 222:
                return "NativeHTTPConnection.doGet error creating SHA1";
            case 223:
                return "%02x";
            case 224:
                return "NativeHTTPConnection.doGet sha1 hashes of file don't match:";
            case 225:
                return "NativeHTTPConnection.doGet Problem getting file hash";
            case 226:
                return "NativeHTTPConnection.doGet Couldn't rename temp file";
            case 227:
                return "NativeHTTPConnection.doGet Couldn't 'rename' the file by copying it either";
            case 228:
                return "NativeHTTPConnection.doGet Was unable to delete temp file";
            case 229:
                return "X-timestamp";
            case 230:
                return "NativeHTTPConnection";
            case 231:
                return "NativeHTTPConnection.run get/download FAIL";
            case 232:
                return "NativeHTTPConnection.run POST IOException";
            case 233:
                return "NativeHTTPConnection.run POST FAIL";
            case 234:
                return "a";
            case 235:
                return ";";
            case 236:
                return "[";
            case 237:
                return "=";
            case 238:
                return ", ";
            case 239:
                return "]";
            case 240:
                return "android.hardware.telephony.data";
            case 241:
                return "phone";
            case 242:
                return "connectivity";
            case 243:
                return "phone";
            case 244:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 245:
                return "connectivity";
            case 246:
                return "AgeRangeResult(isApplicable=";
            case 247:
                return ", error=";
            case 248:
                return ", verificationStatus=";
            case 249:
                return ", ageLowerBound=";
            case 250:
                return ", ageUpperBound=";
            case 251:
                return ", mostRecentApprovalDate=";
            case 252:
                return ")";
            case 253:
                return "msg";
            case 254:
                return TimeAlarm.NOTIFICATION_ID;
            case 255:
                return TimeAlarm.NOTIFICATION_TITLE;
            case NotificationCompat.FLAG_LOCAL_ONLY /* 256 */:
                return TimeAlarm.NOTIFICATION_SOUND;
            case 257:
                return TimeAlarm.NOTIFICATION_USER_ID;
            case 258:
                return TimeAlarm.NOTIFICATION_IMAGE_URL;
            case 259:
                return TimeAlarm.NOTIFICATION_CHANNEL_ID;
            case 260:
                return TimeAlarm.NOTIFICATION_CHANNEL_NAME;
            case 261:
                return TimeAlarm.NOTIFICATION_CHANNEL_DESCRIPTION;
            case 262:
                return TimeAlarm.NOTIFICATION_COLOR;
            case 263:
                return TimeAlarm.NOTIFICATION_ICON_RESOURCE_NAME;
            case 264:
                return "source";
            case 265:
                return TimeAlarm.NOTIFICATION_UNIQUE_ID;
            case 266:
                return TimeAlarm.NOTIFICATION_EXTRA_DATA;
            case 267:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 268:
                return TimeAlarm.NOTIFICATION_TITLE;
            case 269:
                return "msg";
            case 270:
                return TimeAlarm.NOTIFICATION_CHRONOS_ID;
            case 271:
                return TimeAlarm.NOTIFICATION_UNIQUE_ID;
            case 272:
                return TimeAlarm.NOTIFICATION_GAME_ID;
            case 273:
                return TimeAlarm.NOTIFICATION_USER_ID;
            case 274:
                return TimeAlarm.NOTIFICATION_ID;
            case 275:
                return "source";
            case 276:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 277:
                return "tap";
            case 278:
                return TimeAlarm.NOTIFICATION_CHANNEL_ID;
            case 279:
                return TimeAlarm.NOTIFICATION_EXTRA_DATA;
            case 280:
                return "localNotifications";
            case 281:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 282:
                return "localNotifications";
            case 283:
                return TimeAlarm.NOTIFICATION_USER_ID;
            case 284:
                return TimeAlarm.NOTIFICATION_SOUND;
            case 285:
                return TimeAlarm.NOTIFICATION_TITLE;
            case 286:
                return TimeAlarm.NOTIFICATION_IMAGE_URL;
            case 287:
                return "msg";
            case 288:
                return TimeAlarm.NOTIFICATION_ID;
            case 289:
                return TimeAlarm.NOTIFICATION_CHANNEL_ID;
            case 290:
                return TimeAlarm.NOTIFICATION_CHANNEL_NAME;
            case 291:
                return TimeAlarm.NOTIFICATION_CHANNEL_DESCRIPTION;
            case 292:
                return TimeAlarm.NOTIFICATION_ICON_RESOURCE_NAME;
            case 293:
                return TimeAlarm.NOTIFICATION_COLOR;
            case 294:
                return "source";
            case 295:
                return TimeAlarm.NOTIFICATION_UNIQUE_ID;
            case 296:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 297:
                return TimeAlarm.NOTIFICATION_EXTRA_DATA;
            case 298:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 299:
                return "GameApp";
            case 300:
                return "GameApp.cancelAllNotifications()";
            case 301:
                return "localNotifications";
            case 302:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 303:
                return TimeAlarm.NOTIFICATION_ID;
            case 304:
                return TimeAlarm.NOTIFICATION_USER_ID;
            case 305:
                return TimeAlarm.NOTIFICATION_SOUND;
            case 306:
                return TimeAlarm.NOTIFICATION_TITLE;
            case StatusLine.HTTP_TEMP_REDIRECT /* 307 */:
                return TimeAlarm.NOTIFICATION_IMAGE_URL;
            case StatusLine.HTTP_PERM_REDIRECT /* 308 */:
                return TimeAlarm.NOTIFICATION_CHANNEL_ID;
            case 309:
                return TimeAlarm.NOTIFICATION_CHANNEL_NAME;
            case 310:
                return TimeAlarm.NOTIFICATION_CHANNEL_DESCRIPTION;
            case 311:
                return TimeAlarm.NOTIFICATION_ICON_RESOURCE_NAME;
            case 312:
                return TimeAlarm.NOTIFICATION_COLOR;
            case 313:
                return "source";
            case 314:
                return "msg";
            case 315:
                return TimeAlarm.NOTIFICATION_UNIQUE_ID;
            case 316:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 317:
                return TimeAlarm.NOTIFICATION_EXTRA_DATA;
            case 318:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 319:
                return "localNotifications";
            case 320:
                return "localNotifications";
            case 321:
                return "GameApp";
            case 322:
                return "Gameapp.cancelNotification()";
            case 323:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 324:
                return "com.supercell.clashroyale";
            case 325:
                return "Alarm fire time is in the past fireTime=";
            case 326:
                return " timeNow=";
            case 327:
                return " id=";
            case 328:
                return "/shared_prefs/localPrefs-plain.xml";
            case 329:
                return "GameApp";
            case 330:
                return "debuggerException";
            case 331:
                return "GameApp.debuggerWarning:";
            case 332:
                return "GameApp";
            case 333:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 334:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 335:
                return "com.huawei.android.util.HwNotchSizeUtil";
            case 336:
                return "getNotchSize";
            case 337:
                return "com.huawei.android.util.HwNotchSizeUtil";
            case 338:
                return "hasNotchInScreen";
            case 339:
                return "EnabledFeatures";
            case 340:
                return "com.supercell.titan.BuildConfig";
            case 341:
                return "BuildConfig does not have field EnabledFeatures, for checking if '";
            case 342:
                return "' is enabled.";
            case 343:
                return "GameApp";
            case 344:
                return "audio";
            case 345:
                return "android.settings.APP_NOTIFICATION_SETTINGS";
            case 346:
                return "android.provider.extra.APP_PACKAGE";
            case 347:
                return "app_package";
            case 348:
                return "app_uid";
            case 349:
                return "GameApp";
            case 350:
                return "reloadApp";
            case 351:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 352:
                return "vibrator";
            case 353:
                return "GameApp";
            case 354:
                return "GameApp.vibrateDevice()";
            case 355:
                return "GameApp";
            case 356:
                return ".BuildConfig";
            case 357:
                return "sc_manifest_package_name";
            case 358:
                return "sc_manifest_package_name not found from project resources. Please add it for getBuildConfigFromGame() to work. ";
            case 359:
                return "Cannot find value for project BuildConfig key: ";
            case 360:
                return "integer";
            case 361:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 362:
                return "string";
            case 363:
                return "GameApp.getStringResourceByName unable to find String with id:";
            case 364:
                return "GameApp";
            case 365:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 366:
                return "dsn";
            case 367:
                return "sentry_preferences";
            case 368:
                return "/crashreport.dsn/";
            case 369:
                return "/";
            case 370:
                return "GameApp";
            case 371:
                return "Sentry custom dsn handling failed: ";
            case 372:
                return "wifi";
            case 373:
                return "notification";
            case 374:
                return "window";
            case 375:
                return "GameApp";
            case 376:
                return "OnBackInvokedCallback already registered";
            case 377:
                return "googleplay_clientid";
            case 378:
                return "this game";
            case 379:
                return "app_name";
            case 380:
                return NativeDialogManager.VISIBLE_NATIVE_DIALOG_TAG;
            case 381:
                return "wifi";
            case 382:
                return NotificationCompat.CATEGORY_ALARM;
            case 383:
                return "6.0";
            case 384:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 385:
                return ApplicationUtilBase.PREFERENCES_OLD;
            case 386:
                return "titan";
            case 387:
                return "localPrefs-plain";
            case 388:
                return "localNotifications";
            case 389:
                return "localPrefs";
            case 390:
                return ApplicationUtilBase.PREFERENCES_NEW;
            case 391:
                return "com.oppo.feature.screen.heteromorphism";
            case 392:
                return TimeAlarm.NOTIFICATION_ID;
            case 393:
                return "msg";
            case 394:
                return TimeAlarm.NOTIFICATION_TITLE;
            case 395:
                return "input_method";
            case 396:
                return "checkUpdate";
            case 397:
                return "com.supercell.titan.AppUpdater";
            case 398:
                return "display";
            case 399:
                return "Game has created ridiculous amount of notifications count=";
            case 400:
                return "/shared_prefs/localPrefs-plain.xml";
            case 401:
                return TimeAlarm.NOTIFICATION_TITLE;
            case 402:
                return TimeAlarm.NOTIFICATION_SOUND;
            case 403:
                return "msg";
            case 404:
                return TimeAlarm.NOTIFICATION_USER_ID;
            case 405:
                return TimeAlarm.NOTIFICATION_ID;
            case 406:
                return TimeAlarm.NOTIFICATION_IMAGE_URL;
            case 407:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 408:
                return "source";
            case 409:
                return TimeAlarm.NOTIFICATION_UNIQUE_ID;
            case 410:
                return TimeAlarm.NOTIFICATION_EXTRA_DATA;
            case 411:
                return "GameApp";
            case 412:
                return "onStop()";
            case 413:
                return "localNotifications";
            case 414:
                return "localNotifications";
            case 415:
                return "GameApp";
            case 416:
                return "Cannot remove activity event listener from empty list.";
            case 417:
                return "GameApp";
            case 418:
                return "GameApp.requestBackup";
            case 419:
                return "runOnView when view = null, ";
            case 420:
                return "android.intent.action.VIEW";
            case StatusLine.HTTP_MISDIRECTED_REQUEST /* 421 */:
                return "com.android.vending";
            case 422:
                return "https://play.google.com/d?id=";
            case 423:
                return "&referrer=";
            case 424:
                return "overlay";
            case 425:
                return "callerId";
            case 426:
                return "https://play.google.com/store/apps/details?id=";
            case 427:
                return "android.media.AUDIO_BECOMING_NOISY";
            case 428:
                return "android.intent.action.HEADSET_PLUG";
            case 429:
                return "android.media.VOLUME_CHANGED_ACTION";
            case 430:
                return "android.media.EXTRA_VOLUME_STREAM_TYPE";
            case 431:
                return "a;b";
            case 432:
                return ";";
            case 433:
                return "[";
            case 434:
                return "=";
            case 435:
                return ", ";
            case 436:
                return "]";
            case 437:
                return "User-Agent";
            case 438:
                return "Accept-Encoding";
            case 439:
                return "br, gzip";
            case 440:
                return "Content-Encoding";
            case 441:
                return "br";
            case 442:
                return "gzip";
            case 443:
                return "Unsupported Content-Encoding: ";
            case 444:
                return "ScHTTP";
            case 445:
                return "Aborted before completion";
            case 446:
                return "HTTP download failed: ";
            case 447:
                return "ScHTTP";
            case 448:
                return "Google BillingClient queryProductDetailsAsync failed with responseCode:";
            case 449:
                return " message:";
            case 450:
                return "{GAME}";
            case 451:
                return "OK";
            case 452:
                return "Uninstall";
            case 453:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 454:
                return "HeaderNames length=%d does not match HeaderValues length=%d.";
            case 455:
                return "NativeHTTPClientManager";
            case 456:
                return "NativeHTTPClientManager";
            case 457:
                return "http fail";
            case 458:
                return "android.intent.action.SEND";
            case 459:
                return "text/plain";
            case 460:
                return "android.intent.extra.TEXT";
            case 461:
                return "android.intent.action.SEND";
            case 462:
                return "text/plain";
            case 463:
                return ActionBroadcastReceiver.KEY_URL_TITLE;
            case 464:
                return "android.intent.extra.TEXT";
            case 465:
                return ".nativesharing.fileprovider";
            case 466:
                return "android.intent.action.SEND_MULTIPLE";
            case 467:
                return "*/*";
            case 468:
                return "android.intent.extra.STREAM";
            case 469:
                return "wifi";
            case 470:
                return TimeAlarm.NOTIFICATION_TITLE;
            case 471:
                return "button";
            case 472:
                return "button2";
            case 473:
                return "button3";
            case 474:
                return "message";
            case 475:
                return TimeAlarm.NOTIFICATION_ID;
            case 476:
                return FirebaseAnalytics.Param.LEVEL;
            case 477:
                return "scale";
            case 478:
                return NotificationCompat.CATEGORY_STATUS;
            case 479:
                return "android.intent.action.BATTERY_CHANGED";
            case 480:
                return "android.intent.action.BATTERY_CHANGED";
            case 481:
                return "android.intent.action.BATTERY_CHANGED";
            case 482:
                return "LAST_APPUPDATE_REQUESTED";
            case 483:
                return "APP_UPDATE_REQUESTED_TIME (";
            case 484:
                return ") is in invalid format";
            case 485:
                return "AppUpdater";
            case 486:
                return "onError(%d)";
            case 487:
                return "PlayCore";
            case 488:
                return "requestUpdateInfo(%s)";
            case 489:
                return "fb://";
            case 490:
                return "com.facebook.katana";
            case 491:
                return "android.intent.action.VIEW";
            case 492:
                return "android_id";
            case 493:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 494:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 495:
                return "[A-Z]{2}";
            case 496:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 497:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 498:
                return "activity";
            case 499:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 500:
                return "-";
            case 501:
                return "SERVER_ENVIRONMENT";
            case 502:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 503:
                return "/proc/meminfo";
            case 504:
                return "\\s+";
            case 505:
                return "android.hardware.audio.low_latency";
            case 506:
                return "android.hardware.audio.pro";
            case 507:
                return "market://details?id=";
            case 508:
                return "android.intent.action.VIEW";
            case 509:
                return "https://";
            case 510:
                return "android.intent.action.VIEW";
            case 511:
                return "http://";
            case NotificationCompat.FLAG_GROUP_SUMMARY /* 512 */:
                return "market://";
            case 513:
                return "mailto:";
            case 514:
                return "android.intent.action.SENDTO";
            case 515:
                return "Send email";
            case 516:
                return "settings://";
            case 517:
                return "fb://";
            case 518:
                return "market://play.google.com/store/apps/details?id=";
            case 519:
                return "market://details?id=";
            case 520:
                return "ApplicationUtil";
            case 521:
                return "Error getting paste string data";
            case 522:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 523:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 524:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 525:
                return "ScExternalWebView";
            case 526:
                return "Failed to finish Custom Tabs activity: ";
            case 527:
                return "Failed to unbind Custom Tabs service: ";
            case 528:
                return "ApplicationUtil";
            case 529:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 530:
                return "GooglePlayServicesNotAvailableException with no message";
            case 531:
                return "IOException with no message";
            case 532:
                return "fullPrivacy";
            case 533:
                return "country_code";
            case 534:
                return "customMetadata";
            case 535:
                return "tags";
            case 536:
                return "customIssueFields";
            case 537:
                return "initialUserMessage";
            case 538:
                return "enableContactUs";
            case 539:
                return "AFTER_MARKING_ANSWER_UNHELPFUL";
            case 540:
                return "AFTER_VIEWING_FAQS";
            case 541:
                return "NEVER";
            case 542:
                return "ALWAYS";
            case 543:
                return "alert";
            case 544:
                return "type";
            case 545:
                return FirebaseAnalytics.Param.VALUE;
            case 546:
                return "type";
            case 547:
                return FirebaseAnalytics.Param.VALUE;
            case 548:
                return ",";
            case 549:
                return ",";
            case 550:
                return "sl";
            case 551:
                return "singleline";
            case 552:
                return "ml";
            case 553:
                return "multiline";
            case 554:
                return "n";
            case 555:
                return "number";
            case 556:
                return "dd";
            case 557:
                return "dropdown";
            case 558:
                return "dt";
            case 559:
                return "date";
            case 560:
                return "b";
            case 561:
                return "checkbox";
            case 562:
                return "HelpshiftTitan";
            case 563:
                return "Cannot start Helpshift, GameApp instance is null";
            case 564:
                return "secure-playback";
            case 565:
                return "adaptive-playback";
            case 566:
                return "|";
            case 567:
                return "hw|";
            case 568:
                return "sw|";
            case 569:
                return "omx.google.";
            case 570:
                return "c2.android.";
            case 571:
                return ".sw.";
            case 572:
                return "Google BillingClient billing result was unhandled with code: ";
            case 573:
                return " and message: ";
            case 574:
                return "PurchaseManagerGoogle";
            case 575:
                return "getPendingPurchases() billingInitResult != BillingClient.BillingResponseCode.OK";
            case 576:
                return "Error getting Usercentrics metadata: ";
            case 577:
                return "UsercentricsInitializer";
            case 578:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 579:
                return HttpUrl.FRAGMENT_ENCODE_SET;
            case 580:
                return "latest";
            case 581:
                return "com.supercell.titan.usercentrics.ruleset_id";
            case 582:
                return "UsercentricsInitializer";
            case 583:
                return "Error initializing Usercentrics. Initializing without ruleset id. Please add ruleset id for key com.supercell.titan.usercentrics.ruleset_id meta-data of AndroidManifest.xml.";
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m13298a(Class cls, int i) {
    }

    /* JADX INFO: renamed from: b */
    public static int m13299b(int i) {
        return 0;
    }
}
