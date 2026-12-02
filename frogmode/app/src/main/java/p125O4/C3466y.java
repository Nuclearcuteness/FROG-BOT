package p125O4;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import p041E6.C0900B;
import p041E6.C0914m;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: O4.y */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3466y implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f12533m;

    /* renamed from: n */
    public final /* synthetic */ Context f12534n;

    /* renamed from: o */
    public final /* synthetic */ String f12535o;

    public /* synthetic */ C3466y(int i8, Context context, String str) {
        this.f12533m = i8;
        this.f12534n = context;
        this.f12535o = str;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        Object m7903z;
        Object m7903z2;
        switch (this.f12533m) {
            case 0:
                C3467y0 c3467y0 = C3467y0.f12539a;
                Context context = this.f12534n;
                AbstractC5444k.m9025e(context);
                c3467y0.m6277w(context, this.f12535o);
                return C0900B.f3255a;
            case 1:
                Context context2 = this.f12534n;
                String str = this.f12535o;
                C0900B c0900b = C0900B.f3255a;
                try {
                    context2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    m7903z = c0900b;
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    AbstractC3656a.m6791P(EnumC3170a.f11394S, new Object[0], null, m1988a, AbstractC10303E.m16471y("surface", "detail-trailer"), 2);
                    Toast.makeText(context2, "No app here can play the trailer.", 0).show();
                }
                return c0900b;
            default:
                Context context3 = this.f12534n;
                String str2 = this.f12535o;
                C0900B c0900b2 = C0900B.f3255a;
                try {
                    context3.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str2)));
                    m7903z2 = c0900b2;
                } catch (Throwable th2) {
                    m7903z2 = AbstractC4759u.m7903z(th2);
                }
                Throwable m1988a2 = C0914m.m1988a(m7903z2);
                if (m1988a2 != null) {
                    Toast.makeText(context3, AbstractC3656a.m6791P(EnumC3170a.f11417j0, new Object[0], null, m1988a2, null, 10).m5556e(null), 1).show();
                }
                return c0900b2;
        }
    }
}
