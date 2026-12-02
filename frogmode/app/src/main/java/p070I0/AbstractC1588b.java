package p070I0;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import p195W6.AbstractC5444k;
import p199X1.C5640w;
import p246c3.C6483m;
import p303j.LayoutInflaterFactory2C8877u;
import p349o.MenuItemC10324t;
import p351o1.InterfaceMenuItemC10337a;
import p384s.C10817H;

/* renamed from: I0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC1588b {

    /* renamed from: a */
    public Object f5600a;

    /* renamed from: b */
    public Object f5601b;

    public AbstractC1588b(Context context) {
        this.f5600a = context;
    }

    /* renamed from: c */
    public abstract void mo3511c(C6483m c6483m);

    /* renamed from: d */
    public void m3512d() {
        C5640w c5640w = (C5640w) this.f5600a;
        if (c5640w != null) {
            try {
                ((LayoutInflaterFactory2C8877u) this.f5601b).f37148q.unregisterReceiver(c5640w);
            } catch (IllegalArgumentException unused) {
            }
            this.f5600a = null;
        }
    }

    /* renamed from: e */
    public abstract IntentFilter mo3513e();

    /* renamed from: f */
    public abstract int[] mo3514f(int i8);

    /* renamed from: g */
    public abstract int mo3515g();

    /* renamed from: h */
    public String mo3516h() {
        return null;
    }

    /* renamed from: i */
    public MenuItem m3517i(MenuItem menuItem) {
        if (!(menuItem instanceof InterfaceMenuItemC10337a)) {
            return menuItem;
        }
        InterfaceMenuItemC10337a interfaceMenuItemC10337a = (InterfaceMenuItemC10337a) menuItem;
        if (((C10817H) this.f5601b) == null) {
            this.f5601b = new C10817H(0);
        }
        MenuItem menuItem2 = (MenuItem) ((C10817H) this.f5601b).get(interfaceMenuItemC10337a);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC10324t menuItemC10324t = new MenuItemC10324t((Context) this.f5600a, interfaceMenuItemC10337a);
        ((C10817H) this.f5601b).put(interfaceMenuItemC10337a, menuItemC10324t);
        return menuItemC10324t;
    }

    /* renamed from: j */
    public int[] m3518j(int i8, int i9) {
        if (i8 < 0 || i9 < 0 || i8 == i9) {
            return null;
        }
        int[] iArr = (int[]) this.f5601b;
        iArr[0] = i8;
        iArr[1] = i9;
        return iArr;
    }

    /* renamed from: k */
    public String m3519k() {
        String str = (String) this.f5600a;
        if (str != null) {
            return str;
        }
        AbstractC5444k.m9032l("text");
        throw null;
    }

    /* renamed from: l */
    public void mo3520l(String str) {
        this.f5600a = str;
    }

    /* renamed from: m */
    public abstract void mo3521m();

    /* renamed from: n */
    public abstract int[] mo3522n(int i8);

    /* renamed from: o */
    public void m3523o() {
        m3512d();
        IntentFilter mo3513e = mo3513e();
        if (mo3513e.countActions() == 0) {
            return;
        }
        if (((C5640w) this.f5600a) == null) {
            this.f5600a = new C5640w(3, this);
        }
        ((LayoutInflaterFactory2C8877u) this.f5601b).f37148q.registerReceiver((C5640w) this.f5600a, mo3513e);
    }

    public AbstractC1588b() {
        this.f5601b = new int[2];
    }

    public AbstractC1588b(LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u) {
        this.f5601b = layoutInflaterFactory2C8877u;
    }
}
