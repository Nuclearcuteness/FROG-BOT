package p049F5;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.C6057u;
import android.support.v4.media.session.C6062z;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.cast.AbstractC6685d;
import com.google.android.gms.internal.cast.AbstractC6753u;
import com.google.android.gms.internal.cast.BinderC6737q;
import com.google.android.gms.internal.cast.C6642S1;
import com.google.android.gms.internal.cast.C6697g;
import java.lang.reflect.Field;
import java.util.HashSet;
import p007A7.C0178b;
import p020C2.C0445e;
import p026D.C0478A;
import p040E5.AbstractC0879g;
import p040E5.AbstractC0898z;
import p040E5.C0866B;
import p040E5.C0872H;
import p040E5.C0876d;
import p040E5.C0877e;
import p058G5.C1298a;
import p058G5.C1303f;
import p058G5.C1305h;
import p067H5.C1483j;
import p083J5.C1930b;
import p083J5.C1934f;
import p083J5.C1940l;
import p083J5.C1947s;
import p083J5.C1951w;
import p091K4.C2385c7;
import p101L5.C2961c;
import p110M5.C3085d;
import p118N5.C3179B;
import p118N5.C3185e;
import p118N5.C3188h;
import p118N5.C3189i;
import p118N5.C3192l;
import p118N5.C3204x;
import p118N5.C3205y;
import p118N5.InterfaceC3191k;
import p134P5.AbstractC3556s;
import p185V5.InterfaceC5037a;
import p220Z5.HandlerC5847e;
import p283g6.C7516d;

/* renamed from: F5.d */
/* loaded from: classes3.dex */
public final class C1096d extends AbstractC1099g {

    /* renamed from: m */
    public static final C1930b f3888m = new C1930b("CastSession", null);

    /* renamed from: c */
    public final Context f3889c;

    /* renamed from: d */
    public final HashSet f3890d;

    /* renamed from: e */
    public final InterfaceC1110r f3891e;

    /* renamed from: f */
    public final C1095c f3892f;

    /* renamed from: g */
    public final BinderC6737q f3893g;

    /* renamed from: h */
    public final C1483j f3894h;

    /* renamed from: i */
    public C0872H f3895i;

    /* renamed from: j */
    public C1305h f3896j;

    /* renamed from: k */
    public CastDevice f3897k;

    /* renamed from: l */
    public C6642S1 f3898l;

    public C1096d(Context context, String str, String str2, C1095c c1095c, BinderC6737q binderC6737q, C1483j c1483j) {
        super(context, str, str2);
        this.f3890d = new HashSet();
        this.f3889c = context.getApplicationContext();
        this.f3892f = c1095c;
        this.f3893g = binderC6737q;
        this.f3894h = c1483j;
        InterfaceC5037a m2214c = m2214c();
        BinderC1085A binderC1085A = new BinderC1085A(this);
        C1930b c1930b = AbstractC6685d.f26976a;
        InterfaceC1110r interfaceC1110r = null;
        if (m2214c != null) {
            try {
                interfaceC1110r = AbstractC6685d.m11930b(context).m11990R1(c1095c, m2214c, binderC1085A);
            } catch (C1097e | RemoteException e3) {
                AbstractC6685d.f26976a.m3976a(e3, "Unable to call %s on %s.", "newCastSessionImpl", C6697g.class.getSimpleName());
            }
        }
        this.f3891e = interfaceC1110r;
    }

    /* renamed from: e */
    public static void m2208e(C1096d c1096d, int i8) {
        C1483j c1483j = c1096d.f3894h;
        if (c1483j.f5200q) {
            c1483j.f5200q = false;
            C1305h c1305h = c1483j.f5197n;
            if (c1305h != null) {
                c1305h.m2770q(c1483j.f5196m);
            }
            c1483j.f5186c.m12022Q1(null);
            C0178b c0178b = c1483j.f5191h;
            if (c0178b != null) {
                c0178b.m455z();
                c0178b.f636q = null;
            }
            C0178b c0178b2 = c1483j.f5192i;
            if (c0178b2 != null) {
                c0178b2.m455z();
                c0178b2.f636q = null;
            }
            C6062z c6062z = c1483j.f5199p;
            if (c6062z != null) {
                c6062z.m10088X(null, null);
                c1483j.f5199p.m10089Z(new MediaMetadataCompat(new Bundle()));
                c1483j.m3181j(0, null);
            }
            C6062z c6062z2 = c1483j.f5199p;
            if (c6062z2 != null) {
                c6062z2.m10087W(false);
                C6057u c6057u = (C6057u) c1483j.f5199p.f24121n;
                c6057u.f24112e.kill();
                int i9 = Build.VERSION.SDK_INT;
                MediaSession mediaSession = c6057u.f24108a;
                if (i9 == 27) {
                    try {
                        Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                        declaredField.setAccessible(true);
                        Handler handler = (Handler) declaredField.get(mediaSession);
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                    } catch (Exception e3) {
                        Log.w("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e3);
                    }
                }
                mediaSession.setCallback(null);
                c6057u.f24109b.f24107e.set(null);
                mediaSession.release();
                c1483j.f5199p = null;
            }
            c1483j.f5197n = null;
            c1483j.f5198o = null;
            c1483j.m3179h();
            if (i8 == 0) {
                c1483j.m3180i();
            }
        }
        C0872H c0872h = c1096d.f3895i;
        if (c0872h != null) {
            C3192l m5577b = C3192l.m5577b();
            m5577b.f11531d = C0866B.f3061n;
            m5577b.f11530c = 8403;
            c0872h.m5472c(1, m5577b.m5578a());
            c0872h.m1958h();
            c0872h.m1956f(c0872h.f3084j);
            c1096d.f3895i = null;
        }
        c1096d.f3897k = null;
        C1305h c1305h2 = c1096d.f3896j;
        if (c1305h2 != null) {
            c1305h2.m2773u(null);
            c1096d.f3896j = null;
        }
    }

    /* renamed from: f */
    public static void m2209f(C1096d c1096d, String str, C0478A c0478a) {
        int i8 = 0;
        C1930b c1930b = f3888m;
        if (c1096d.f3891e == null) {
            return;
        }
        try {
            boolean m1213e = c0478a.m1213e();
            InterfaceC1110r interfaceC1110r = c1096d.f3891e;
            if (!m1213e) {
                Exception m1211c = c0478a.m1211c();
                if (!(m1211c instanceof C3085d)) {
                    C1108p c1108p = (C1108p) interfaceC1110r;
                    Parcel m9630k0 = c1108p.m9630k0();
                    m9630k0.writeInt(2476);
                    c1108p.m9627P1(m9630k0, 5);
                    return;
                }
                int i9 = ((C3085d) m1211c).f11096m.f26697m;
                C1108p c1108p2 = (C1108p) interfaceC1110r;
                Parcel m9630k02 = c1108p2.m9630k0();
                m9630k02.writeInt(i9);
                c1108p2.m9627P1(m9630k02, 5);
                return;
            }
            C1947s c1947s = (C1947s) c0478a.m1212d();
            Status status = c1947s.f7018m;
            if (!(status.f26697m <= 0)) {
                c1930b.m3977b("%s() -> failure result", str);
                int i10 = status.f26697m;
                C1108p c1108p3 = (C1108p) interfaceC1110r;
                Parcel m9630k03 = c1108p3.m9630k0();
                m9630k03.writeInt(i10);
                c1108p3.m9627P1(m9630k03, 5);
                return;
            }
            c1930b.m3977b("%s() -> success result", str);
            C1305h c1305h = new C1305h(new C1940l());
            c1096d.f3896j = c1305h;
            c1305h.m2773u(c1096d.f3895i);
            c1096d.f3896j.m2768o(new C1090F(i8, c1096d));
            c1096d.f3896j.m2772t();
            C1483j c1483j = c1096d.f3894h;
            C1305h c1305h2 = c1096d.f3896j;
            AbstractC3556s.m6541b();
            c1483j.m3172a(c1305h2, c1096d.f3897k);
            C0876d c0876d = c1947s.f7019n;
            AbstractC3556s.m6544e(c0876d);
            String str2 = c1947s.f7020o;
            String str3 = c1947s.f7021p;
            AbstractC3556s.m6544e(str3);
            boolean z8 = c1947s.f7022q;
            C1108p c1108p4 = (C1108p) interfaceC1110r;
            Parcel m9630k04 = c1108p4.m9630k0();
            AbstractC6753u.m12046c(m9630k04, c0876d);
            m9630k04.writeString(str2);
            m9630k04.writeString(str3);
            m9630k04.writeInt(z8 ? 1 : 0);
            c1108p4.m9627P1(m9630k04, 4);
        } catch (RemoteException e3) {
            c1930b.m3976a(e3, "Unable to call %s on %s.", "methods", InterfaceC1110r.class.getSimpleName());
        }
    }

    /* renamed from: d */
    public final void m2210d(final double d8) {
        AbstractC3556s.m6541b();
        final C0872H c0872h = this.f3895i;
        if (c0872h == null || !c0872h.m1960j()) {
            return;
        }
        if (Double.isInfinite(d8) || Double.isNaN(d8)) {
            throw new IllegalArgumentException("Volume cannot be " + d8);
        }
        C3192l m5577b = C3192l.m5577b();
        m5577b.f11531d = new InterfaceC3191k() { // from class: E5.A
            @Override // p118N5.InterfaceC3191k
            public final void accept(Object obj, Object obj2) {
                C0872H c0872h2 = C0872H.this;
                c0872h2.getClass();
                C1934f c1934f = (C1934f) ((C1951w) obj).m11621e();
                double d9 = c0872h2.f3095u;
                boolean z8 = c0872h2.f3096v;
                Parcel m9630k0 = c1934f.m9630k0();
                m9630k0.writeDouble(d8);
                m9630k0.writeDouble(d9);
                int i8 = AbstractC6753u.f27176a;
                m9630k0.writeInt(z8 ? 1 : 0);
                c1934f.m9628Q1(m9630k0, 7);
                ((C7516d) obj2).m13036b(null);
            }
        };
        m5577b.f11530c = 8411;
        c0872h.m5472c(1, m5577b.m5578a());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0046  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2211g(Bundle bundle) {
        boolean z8;
        CastDevice m11601b = CastDevice.m11601b(bundle);
        this.f3897k = m11601b;
        if (m11601b != null) {
            C0872H c0872h = this.f3895i;
            if (c0872h != null) {
                C3192l m5577b = C3192l.m5577b();
                m5577b.f11531d = C0866B.f3061n;
                m5577b.f11530c = 8403;
                c0872h.m5472c(1, m5577b.m5578a());
                c0872h.m1958h();
                c0872h.m1956f(c0872h.f3084j);
                this.f3895i = null;
            }
            f3888m.m3977b("Acquiring a connection to Google Play Services for %s", this.f3897k);
            CastDevice castDevice = this.f3897k;
            AbstractC3556s.m6544e(castDevice);
            Bundle bundle2 = new Bundle();
            C1095c c1095c = this.f3892f;
            C1298a c1298a = c1095c == null ? null : c1095c.f3879r;
            C1303f c1303f = c1298a != null ? c1298a.f4438p : null;
            boolean z9 = c1298a != null && c1298a.f4439q;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", c1303f != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z9);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.f3893g.f27161k);
            C6062z c6062z = new C6062z(castDevice, new C1092H(0, this));
            c6062z.f24123p = bundle2;
            C0877e c0877e = new C0877e(c6062z);
            Context context = this.f3889c;
            int i8 = AbstractC0879g.f3140a;
            C0872H c0872h2 = new C0872H(context, c0877e);
            c0872h2.f3082D.add(new C1102j(this));
            this.f3895i = c0872h2;
            C3189i m5471b = c0872h2.m5471b(c0872h2.f3084j);
            C2385c7 c2385c7 = new C2385c7();
            C0445e c0445e = new C0445e(4, c0872h2);
            C0866B c0866b = C0866B.f3062o;
            c2385c7.f8650p = m5471b;
            c2385c7.f8648n = c0445e;
            c2385c7.f8649o = c0866b;
            c2385c7.f8651q = new C2961c[]{AbstractC0898z.f3250a};
            c2385c7.f8647m = 8428;
            C3188h c3188h = m5471b.f11527a;
            AbstractC3556s.m6545f(c3188h, "Key must not be null");
            C3189i c3189i = (C3189i) c2385c7.f8650p;
            C2961c[] c2961cArr = (C2961c[]) c2385c7.f8651q;
            int i9 = c2385c7.f8647m;
            C6062z c6062z2 = new C6062z(c2385c7, c3189i, c2961cArr, i9);
            C0445e c0445e2 = new C0445e(c2385c7, c3188h);
            AbstractC3556s.m6545f(c3189i.f11527a, "Listener has already been released.");
            C3185e c3185e = c0872h2.f11108i;
            c3185e.getClass();
            C7516d c7516d = new C7516d();
            c3185e.m5573e(c7516d, i9, c0872h2);
            C3204x c3204x = new C3204x(new C3179B(new C3205y(c6062z2, c0445e2), c7516d), c3185e.f11520u.get(), c0872h2);
            HandlerC5847e handlerC5847e = c3185e.f11524y;
            handlerC5847e.sendMessage(handlerC5847e.obtainMessage(8, c3204x));
            return;
        }
        AbstractC3556s.m6541b();
        InterfaceC1117y interfaceC1117y = this.f3901a;
        if (interfaceC1117y != null) {
            try {
                C1115w c1115w = (C1115w) interfaceC1117y;
                Parcel m9626D0 = c1115w.m9626D0(c1115w.m9630k0(), 9);
                int i10 = AbstractC6753u.f27176a;
                z8 = m9626D0.readInt() != 0;
                m9626D0.recycle();
            } catch (RemoteException e3) {
                AbstractC1099g.f3900b.m3976a(e3, "Unable to call %s on %s.", "isResuming", InterfaceC1117y.class.getSimpleName());
            }
            if (z8) {
                InterfaceC1117y interfaceC1117y2 = this.f3901a;
                if (interfaceC1117y2 == null) {
                    return;
                }
                try {
                    C1115w c1115w2 = (C1115w) interfaceC1117y2;
                    Parcel m9630k0 = c1115w2.m9630k0();
                    m9630k0.writeInt(2151);
                    c1115w2.m9627P1(m9630k0, 12);
                    return;
                } catch (RemoteException e8) {
                    AbstractC1099g.f3900b.m3976a(e8, "Unable to call %s on %s.", "notifyFailedToStartSession", InterfaceC1117y.class.getSimpleName());
                    return;
                }
            }
            InterfaceC1117y interfaceC1117y3 = this.f3901a;
            if (interfaceC1117y3 == null) {
                return;
            }
            try {
                C1115w c1115w3 = (C1115w) interfaceC1117y3;
                Parcel m9630k02 = c1115w3.m9630k0();
                m9630k02.writeInt(2153);
                c1115w3.m9627P1(m9630k02, 15);
                return;
            } catch (RemoteException e9) {
                AbstractC1099g.f3900b.m3976a(e9, "Unable to call %s on %s.", "notifyFailedToResumeSession", InterfaceC1117y.class.getSimpleName());
                return;
            }
        }
        z8 = false;
        if (z8) {
        }
    }
}
