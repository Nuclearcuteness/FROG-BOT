package p040E5;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import p083J5.C1946r;
import p083J5.C1950v;
import p083J5.C1951w;
import p085J7.AbstractC1965l;
import p110M5.InterfaceC3084c;
import p110M5.InterfaceC3088g;
import p110M5.InterfaceC3089h;
import p118N5.C3196p;
import p134P5.AbstractC3556s;
import p134P5.C3540c;
import p134P5.C3548k;
import p151R5.C3988c;
import p274f6.C7320a;
import p395t2.AbstractC10980c;

/* renamed from: E5.D */
/* loaded from: classes3.dex */
public final class C0868D extends AbstractC1965l {

    /* renamed from: l */
    public final /* synthetic */ int f3068l;

    public /* synthetic */ C0868D(int i8) {
        this.f3068l = i8;
    }

    @Override // p085J7.AbstractC1965l
    /* renamed from: i */
    public InterfaceC3084c mo1933i(Context context, Looper looper, C3540c c3540c, Object obj, InterfaceC3088g interfaceC3088g, InterfaceC3089h interfaceC3089h) {
        switch (this.f3068l) {
            case 0:
                C0877e c0877e = (C0877e) obj;
                AbstractC3556s.m6545f(c0877e, "Setting the API options is required.");
                return new C1951w(context, looper, c3540c, c0877e.f3136b, 0, c0877e.f3138d, c0877e.f3139e, (C3196p) interfaceC3088g, (C3196p) interfaceC3089h);
            case 1:
                C0877e c0877e2 = (C0877e) obj;
                AbstractC3556s.m6545f(c0877e2, "Setting the API options is required.");
                return new C1950v(context, looper, c3540c, c0877e2.f3136b, 0, c0877e2.f3137c, c0877e2.f3138d, (C3196p) interfaceC3088g, (C3196p) interfaceC3089h);
            case 2:
                return new C1946r(context, looper, 161, c3540c, interfaceC3088g, interfaceC3089h);
            case 3:
            default:
                return super.mo1933i(context, looper, c3540c, obj, interfaceC3088g, interfaceC3089h);
            case 4:
                c3540c.getClass();
                Integer num = (Integer) c3540c.f12848r;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new C7320a(context, looper, c3540c, bundle, interfaceC3088g, interfaceC3089h);
            case 5:
                throw AbstractC10980c.m17931m(obj);
        }
    }

    @Override // p085J7.AbstractC1965l
    /* renamed from: j */
    public /* synthetic */ InterfaceC3084c mo1934j(Context context, Looper looper, C3540c c3540c, Object obj, C3196p c3196p, C3196p c3196p2) {
        switch (this.f3068l) {
            case 3:
                return new C3988c(context, looper, c3540c, (C3548k) obj, c3196p, c3196p2);
            default:
                return super.mo1934j(context, looper, c3540c, obj, c3196p, c3196p2);
        }
    }
}
