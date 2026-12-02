package p193W4;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import java.util.List;
import p039E4.C0812O;
import p041E6.C0900B;
import p041E6.C0907f;
import p100L4.EnumC2932r;
import p125O4.C3306O;
import p125O4.C3355a1;
import p125O4.InterfaceC3294L;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p228a5.AbstractC5944M;
import p273f5.AbstractC7277l1;
import p446z4.C12438e;
import p446z4.C12447k;

/* renamed from: W4.G1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5267G1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f21280m;

    /* renamed from: n */
    public final /* synthetic */ Context f21281n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f21282o;

    public /* synthetic */ C5267G1(Context context, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f21280m = i8;
        this.f21281n = context;
        this.f21282o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        Context context = this.f21281n;
        InterfaceC5122Z interfaceC5122Z = this.f21282o;
        switch (this.f21280m) {
            case 0:
                C5359i2 c5359i2 = (C5359i2) obj;
                AbstractC5444k.m9028h(c5359i2, "choice");
                if (AbstractC5444k.m9023c(c5359i2.f21757c, "web")) {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(c5359i2.f21756b)));
                } else {
                    int i8 = AbstractC5343e2.f21676c;
                    interfaceC5122Z.setValue(c5359i2);
                }
                return c0900b;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str = (String) interfaceC5122Z.getValue();
                interfaceC5122Z.setValue(null);
                if (!booleanValue || str == null) {
                    Toast.makeText(context, "Storage permission is needed to save MP4 files in Downloads on Android 9 and earlier.", 1).show();
                } else {
                    C3355a1.f12085a.m5987n(context, str, false);
                }
                return c0900b;
            case 2:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "value");
                interfaceC5122Z.setValue(null);
                C12438e c12438e = C12438e.f52436a;
                C12438e.m19672g(str2);
                C12447k c12447k = C12447k.f52458a;
                C12447k.m19684i();
                C0812O c0812o = C0812O.f2913a;
                C0812O.m1848d();
                C0812O.m1863t();
                AbstractC5944M.m9846g(context, "AniList");
                return c0900b;
            case 3:
                EnumC2932r enumC2932r = (EnumC2932r) obj;
                AbstractC5444k.m9028h(enumC2932r, "it");
                int ordinal = enumC2932r.ordinal();
                if (ordinal == 0) {
                    return "Available offline inside the app";
                }
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        return "Both copies, at roughly double the storage";
                    }
                    throw new C0907f();
                }
                C3306O c3306o = C3306O.f11891a;
                List list = AbstractC7277l1.f29576a;
                return AbstractC5147m.m8427F("One MP4 in ", C3306O.m5870g(context, (InterfaceC3294L) interfaceC5122Z.getValue()));
            default:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) interfaceC5122Z.getValue();
                interfaceC5122Z.setValue(null);
                if (!booleanValue2) {
                    Toast.makeText(context, "Storage permission is needed to save MP4 files in Downloads on Android 9 and earlier.", 1).show();
                } else if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                }
                return c0900b;
        }
    }
}
