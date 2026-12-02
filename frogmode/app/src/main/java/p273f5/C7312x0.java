package p273f5;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0914m;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p300i5.AbstractC8150l;
import p349o.AbstractC10303E;

/* renamed from: f5.x0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7312x0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f30018m;

    /* renamed from: n */
    public final /* synthetic */ Context f30019n;

    public /* synthetic */ C7312x0(Context context, int i8) {
        this.f30018m = i8;
        this.f30019n = context;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        Object m7903z;
        Object m7903z2;
        C0900B c0900b = C0900B.f3255a;
        Context context = this.f30019n;
        switch (this.f30018m) {
            case 0:
                List list = AbstractC7277l1.f29576a;
                try {
                    context.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                    m7903z = c0900b;
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (C0914m.m1988a(m7903z) != null) {
                    try {
                        context.startActivity(new Intent("android.settings.SETTINGS"));
                        break;
                    } catch (Throwable th2) {
                        AbstractC4759u.m7903z(th2);
                        break;
                    }
                }
                break;
            case 1:
                List list2 = AbstractC7277l1.f29576a;
                try {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://github.com/sanilili/Anilili")));
                    m7903z2 = c0900b;
                } catch (Throwable th3) {
                    m7903z2 = AbstractC4759u.m7903z(th3);
                }
                Throwable m1988a = C0914m.m1988a(m7903z2);
                if (m1988a != null) {
                    AbstractC3656a.m6791P(EnumC3170a.f11394S, new Object[0], null, m1988a, AbstractC10303E.m16471y("surface", "settings"), 2);
                    break;
                }
                break;
            default:
                AbstractC8150l.m13771b(context);
                break;
        }
        return c0900b;
        return c0900b;
    }
}
