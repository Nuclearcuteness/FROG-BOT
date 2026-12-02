package p101L5;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p134P5.AbstractC3556s;
import p142Q5.AbstractC3703a;
import p403u3.C11272S;
import p442z0.AbstractC12295c;

/* renamed from: L5.a */
/* loaded from: classes3.dex */
public final class C2959a extends AbstractC3703a {

    /* renamed from: m */
    public final int f10691m;

    /* renamed from: n */
    public final int f10692n;

    /* renamed from: o */
    public final PendingIntent f10693o;

    /* renamed from: p */
    public final String f10694p;

    /* renamed from: q */
    public static final C2959a f10690q = new C2959a(0);
    public static final Parcelable.Creator<C2959a> CREATOR = new C0463a(19);

    public C2959a(int i8, int i9, PendingIntent pendingIntent, String str) {
        this.f10691m = i8;
        this.f10692n = i9;
        this.f10693o = pendingIntent;
        this.f10694p = str;
    }

    /* renamed from: b */
    public static String m5233b(int i8) {
        if (i8 == 99) {
            return "UNFINISHED";
        }
        if (i8 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i8) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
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
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i8) {
                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                        return "CANCELED";
                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                        return "TIMEOUT";
                    case AbstractC12295c.f51960e /* 15 */:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return AbstractC0203L.m513n("UNKNOWN_ERROR_CODE(", i8, ")");
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2959a)) {
            return false;
        }
        C2959a c2959a = (C2959a) obj;
        return this.f10692n == c2959a.f10692n && AbstractC3556s.m6547h(this.f10693o, c2959a.f10693o) && AbstractC3556s.m6547h(this.f10694p, c2959a.f10694p);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10692n), this.f10693o, this.f10694p});
    }

    public final String toString() {
        C11272S c11272s = new C11272S(this);
        c11272s.m18518s(m5233b(this.f10692n), "statusCode");
        c11272s.m18518s(this.f10693o, "resolution");
        c11272s.m18518s(this.f10694p, "message");
        return c11272s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 1, 4);
        parcel.writeInt(this.f10691m);
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeInt(this.f10692n);
        AbstractC1957d.m4057R(parcel, 3, this.f10693o, i8);
        AbstractC1957d.m4058S(parcel, 4, this.f10694p);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }

    public C2959a(int i8) {
        this(1, i8, null, null);
    }

    public C2959a(int i8, PendingIntent pendingIntent) {
        this(1, i8, pendingIntent, null);
    }
}
