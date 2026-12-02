package p273f5;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.frogmode.skeleton.R;
import com.google.android.gms.internal.cast.AbstractC6773z;
import java.util.List;
import p003A2.C0044M;
import p003A2.C0070g0;
import p008B.AbstractC0203L;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p041E6.C0907f;
import p100L4.EnumC2956z;
import p109M4.C3057n0;
import p141Q4.C3679c;
import p150R4.C3869c1;
import p150R4.C3968w0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p228a5.C5945M0;
import p261e0.C6928a;
import p277g0.AbstractC7342B;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p300i5.AbstractC8276x5;
import p300i5.C7988U1;
import p300i5.C8265w4;
import p300i5.ViewOnClickListenerC8055b4;
import p419w3.C11729D;

/* renamed from: f5.C */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7190C implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f28937m = 2;

    /* renamed from: n */
    public final /* synthetic */ C5136g0 f28938n;

    /* renamed from: o */
    public final /* synthetic */ AbstractC7342B f28939o;

    /* renamed from: p */
    public final /* synthetic */ Object f28940p;

    /* renamed from: q */
    public final /* synthetic */ AbstractC7342B f28941q;

    /* renamed from: r */
    public final /* synthetic */ Object f28942r;

    /* renamed from: s */
    public final /* synthetic */ Object f28943s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f28944t;

    public /* synthetic */ C7190C(InterfaceC5044e interfaceC5044e, C5132e0 c5132e0, C5130d0 c5130d0, C5132e0 c5132e02, C5136g0 c5136g0, C5130d0 c5130d02, C5130d0 c5130d03) {
        this.f28942r = interfaceC5044e;
        this.f28940p = c5132e0;
        this.f28943s = c5130d0;
        this.f28939o = c5132e02;
        this.f28938n = c5136g0;
        this.f28941q = c5130d02;
        this.f28944t = c5130d03;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8 = 20;
        C5136g0 c5136g0 = this.f28938n;
        int i9 = 0;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f28944t;
        AbstractC7342B abstractC7342B = this.f28941q;
        AbstractC7342B abstractC7342B2 = this.f28939o;
        Object obj2 = this.f28943s;
        int i10 = 3;
        int i11 = 1;
        Object obj3 = this.f28940p;
        Object obj4 = this.f28942r;
        switch (this.f28937m) {
            case 0:
                Uri uri = (Uri) obj;
                if (uri == null) {
                    C3057n0.m5402f(C3057n0.f11008a, "mal_import", "picker.cancelled", null, 12);
                } else {
                    C5136g0 c5136g02 = (C5136g0) interfaceC5122Z;
                    c5136g02.setValue(AbstractC7635F.m13243x((InterfaceC7631D) obj4, null, null, new C7253d1((Context) obj3, uri, (C5945M0) obj2, this.f28938n, (C5136g0) abstractC7342B2, (C5136g0) abstractC7342B, c5136g02, null), 3));
                }
                return c0900b;
            case 1:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$settingsSection");
                C5136g0 c5136g03 = this.f28938n;
                AbstractC0203L.m501b(interfaceC0425y, "Download resolution", new C6928a(new C7306v0((InterfaceC5122Z) obj4, c5136g03, i8), true, 2055733767), 2);
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj2;
                AbstractC0203L.m501b(interfaceC0425y, "Where downloads go", new C6928a(new C7306v0(interfaceC5122Z2, c5136g03, 21), true, -216503618), 2);
                List list = AbstractC7277l1.f29576a;
                String str = (String) ((C5136g0) abstractC7342B2).getValue();
                if (str != null) {
                    AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C3968w0(str, 17), true, -1076955929), 3);
                }
                AbstractC0203L.m501b(interfaceC0425y, "Save location", new C6928a(new C3869c1(obj3, this.f28944t, interfaceC5122Z2, (Object) c5136g03, 12), true, 1335150911), 2);
                String str2 = (String) ((C5136g0) abstractC7342B).getValue();
                if (str2 != null) {
                    AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C3968w0(str2, 18), true, 40773022), 3);
                }
                return c0900b;
            case 2:
                Long m12098z = AbstractC6773z.m12098z(((Integer) obj).intValue(), ((C5132e0) obj3).m8391f());
                if (m12098z != null) {
                    ((C5130d0) obj2).m8390g(0);
                    c5136g0.setValue(Boolean.valueOf(m12098z.longValue() >= ((C5132e0) abstractC7342B2).m8391f()));
                    ((InterfaceC5044e) obj4).mo3i(m12098z, "digit");
                    AbstractC5147m.m8423B((C5130d0) abstractC7342B, 1);
                    AbstractC5147m.m8423B((C5130d0) interfaceC5122Z, 1);
                }
                return c0900b;
            default:
                Context context = (Context) obj;
                AbstractC5444k.m9028h(context, "ctx");
                C3057n0.f11008a.m5415e("PlayerSurface AndroidView factory create PlayerView");
                C11729D c11729d = new C11729D(context);
                c11729d.setPlayer((C7988U1) obj4);
                c11729d.setUseController(false);
                C3679c c3679c = (C3679c) obj3;
                c11729d.setFocusable(!c3679c.m6847i());
                c11729d.setFocusableInTouchMode(!c3679c.m6847i());
                c11729d.setShowSubtitleButton(true);
                c11729d.setShowNextButton(true);
                c11729d.setShowPreviousButton(true);
                c11729d.setShowFastForwardButton(true);
                c11729d.setShowRewindButton(true);
                c11729d.setControllerShowTimeoutMs(c3679c.m6847i() ? 6000 : 5000);
                List list2 = AbstractC8276x5.f35673a;
                EnumC2956z enumC2956z = (EnumC2956z) interfaceC5122Z.getValue();
                AbstractC5444k.m9028h(enumC2956z, "scale");
                int ordinal = enumC2956z.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 1) {
                        i9 = 4;
                    } else {
                        if (ordinal != 2) {
                            throw new C0907f();
                        }
                        i9 = 3;
                    }
                }
                c11729d.setResizeMode(i9);
                c11729d.setBackgroundColor(-16777216);
                c11729d.setControllerVisibilityListener(new C0044M(c3679c, c11729d, c5136g0, i10));
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) obj2;
                if (interfaceC5040a != null) {
                    c11729d.setFullscreenButtonClickListener(new C0070g0(20, interfaceC5040a));
                }
                C8265w4 c8265w4 = new C8265w4((C5136g0) abstractC7342B2, i11);
                View findViewById = c11729d.findViewById(R.id.exo_settings);
                if (findViewById != null) {
                    findViewById.setOnClickListener(new ViewOnClickListenerC8055b4(c11729d, c8265w4));
                }
                ((C5136g0) abstractC7342B).setValue(c11729d);
                return c11729d;
        }
    }

    public /* synthetic */ C7190C(InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z2, C5136g0 c5136g02, Context context, InterfaceC5122Z interfaceC5122Z3, C5136g0 c5136g03) {
        this.f28942r = interfaceC5122Z;
        this.f28938n = c5136g0;
        this.f28943s = interfaceC5122Z2;
        this.f28939o = c5136g02;
        this.f28940p = context;
        this.f28944t = interfaceC5122Z3;
        this.f28941q = c5136g03;
    }

    public /* synthetic */ C7190C(InterfaceC7631D interfaceC7631D, Context context, C5945M0 c5945m0, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04) {
        this.f28942r = interfaceC7631D;
        this.f28940p = context;
        this.f28943s = c5945m0;
        this.f28938n = c5136g0;
        this.f28939o = c5136g02;
        this.f28941q = c5136g03;
        this.f28944t = c5136g04;
    }

    public /* synthetic */ C7190C(C7988U1 c7988u1, C3679c c3679c, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03) {
        this.f28942r = c7988u1;
        this.f28940p = c3679c;
        this.f28943s = interfaceC5040a;
        this.f28944t = interfaceC5122Z;
        this.f28938n = c5136g0;
        this.f28939o = c5136g02;
        this.f28941q = c5136g03;
    }
}
