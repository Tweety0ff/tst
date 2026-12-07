package p016u;

import android.os.ParcelFileDescriptor;
import io.flutter.Build;
import io.flutter.plugin.editing.FlutterTextUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import okhttp3.internal.p015ws.WebSocketProtocol;
import okio.Segment;

/* JADX INFO: renamed from: u.r */
/* JADX INFO: loaded from: classes2.dex */
public class C2421r {

    /* JADX INFO: renamed from: a */
    private static final String f29286a = "Report";

    /* JADX INFO: renamed from: b */
    private static int f29287b = -1;

    /* JADX INFO: renamed from: a */
    private static C2401aw m13359a(String str) {
        if (str == null) {
            return new C2365aC("!");
        }
        if (str.length() < 2) {
            return new C2365aC("!" + str);
        }
        if (str.startsWith("!")) {
            return new C2365aC(str);
        }
        switch (Integer.parseInt(str.substring(0, 2), 16)) {
            case 0:
                return new C2379aa(str);
            case 1:
                return new C2351P(str);
            case 2:
                return new C2370aH(str);
            case 3:
                return new C2413j(str);
            case 4:
                return new C2396ar(str);
            case 5:
                return new C2394ap(str);
            case 6:
                return new C2390al(str);
            case 7:
                return new C2402ax(str);
            case 8:
                return new C2424u(str);
            case 9:
            case 10:
            case 11:
            case 12:
            case FlutterTextUtils.CARRIAGE_RETURN /* 13 */:
            case 14:
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
            case 16:
            case 17:
            case Build.API_LEVELS.API_23 /* 23 */:
            case Build.API_LEVELS.API_25 /* 25 */:
                return new C2429z(str);
            case 18:
            case 24:
            case Build.API_LEVELS.API_30 /* 30 */:
            default:
                return new C2365aC(str);
            case 19:
                return new C2407d(str);
            case 20:
                return new C2358W(str);
            case Build.API_LEVELS.API_21 /* 21 */:
                return new C2381ac(str);
            case Build.API_LEVELS.API_22 /* 22 */:
                return new C2341F(str);
            case Build.API_LEVELS.API_26 /* 26 */:
                return new C2415l(str);
            case 27:
                return new C2410g(str);
            case 28:
                return new C2405b(str);
            case Build.API_LEVELS.API_29 /* 29 */:
                return new C2344I(str);
            case Build.API_LEVELS.API_31 /* 31 */:
                return new C2347L(str);
            case 32:
                return new C2388aj(str);
            case Build.API_LEVELS.API_33 /* 33 */:
                return new C2353R(str);
            case Build.API_LEVELS.API_34 /* 34 */:
                return new C2374aL(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static String m13360b() throws Throwable {
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new ParcelFileDescriptor.AutoCloseInputStream(ParcelFileDescriptor.adoptFd(f29287b))));
            try {
                char[] cArr = new char[Segment.SHARE_MINIMUM];
                while (true) {
                    int i = bufferedReader.read(cArr, 0, Segment.SHARE_MINIMUM);
                    if (i <= 0) {
                        break;
                    }
                    sb.append(cArr, 0, i);
                    if (sb.toString().endsWith("?")) {
                        sb.setLength(sb.length() - 1);
                        break;
                    }
                }
                try {
                    bufferedReader.close();
                } catch (Exception unused) {
                }
                if (sb.length() <= 0) {
                    return null;
                }
                return sb.toString();
            } catch (Exception unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m13361b(String str) {
    }

    /* JADX INFO: renamed from: d */
    public static void m13363d() {
        new C2384af().start();
    }
}
