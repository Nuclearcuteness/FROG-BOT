package p040E5;

import java.util.List;
import org.chromium.net.UrlRequest;
import p095L.C2770w;
import p101L5.C2961c;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: E5.z */
/* loaded from: classes3.dex */
public abstract class AbstractC0898z {

    /* renamed from: a */
    public static final C2961c f3250a;

    /* renamed from: b */
    public static final C2961c f3251b;

    /* renamed from: c */
    public static final C2961c f3252c;

    /* renamed from: d */
    public static final C2961c f3253d;

    /* renamed from: e */
    public static final C2961c[] f3254e;

    static {
        C2961c c2961c = new C2961c("client_side_logging");
        C2961c c2961c2 = new C2961c("cxless_client_minimal");
        f3250a = c2961c2;
        C2961c c2961c3 = new C2961c("cxless_caf_control");
        C2961c c2961c4 = new C2961c("module_flag_control");
        f3251b = c2961c4;
        C2961c c2961c5 = new C2961c("discovery_hint_supply");
        C2961c c2961c6 = new C2961c("relay_casting_set_active_account");
        C2961c c2961c7 = new C2961c("analytics_proto_enum_translation");
        f3252c = c2961c7;
        C2961c c2961c8 = new C2961c("integer_to_integer_map");
        f3253d = c2961c8;
        f3254e = new C2961c[]{c2961c, c2961c2, c2961c3, c2961c4, c2961c5, c2961c6, c2961c7, c2961c8, new C2961c("relay_casting_set_remote_casting_mode"), new C2961c("get_relay_access_token"), new C2961c("get_cast_settings"), new C2961c("set_bundle_setting"), new C2961c("get_client_updated_info")};
    }

    /* renamed from: a */
    public static String m1982a(String str) {
        if (str != null) {
            return C2770w.m5033L(new C2770w(str, (List) null));
        }
        throw new IllegalArgumentException("applicationId cannot be null");
    }

    /* renamed from: b */
    public static String m1983b(int i8) {
        switch (i8) {
            case -1:
                return "SUCCESS_CACHE";
            case 0:
                return "SUCCESS";
            case 1:
            case 9:
            case 11:
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
            default:
                return AbstractC10303E.m16467u(i8, "unknown status code: ");
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 10:
                return "DEVELOPER_ERROR";
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return "ERROR";
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return "INTERRUPTED";
            case AbstractC12295c.f51960e /* 15 */:
                return "TIMEOUT";
            case 16:
                return "CANCELED";
            case 17:
                return "API_NOT_CONNECTED";
            case 18:
                return "DEAD_CLIENT";
            case 19:
                return "REMOTE_EXCEPTION";
            case 20:
                return "CONNECTION_SUSPENDED_DURING_CALL";
            case 21:
                return "RECONNECTION_TIMED_OUT_DURING_UPDATE";
            case 22:
                return "RECONNECTION_TIMED_OUT";
        }
    }
}
