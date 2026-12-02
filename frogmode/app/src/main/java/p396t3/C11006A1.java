package p396t3;

import android.content.ComponentName;
import android.media.session.MediaSession;
import android.os.Bundle;
import p008B.AbstractC0203L;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: t3.A1 */
/* loaded from: classes3.dex */
public final class C11006A1 implements InterfaceC11127x1 {

    /* renamed from: f */
    public static final String f46771f;

    /* renamed from: g */
    public static final String f46772g;

    /* renamed from: h */
    public static final String f46773h;

    /* renamed from: i */
    public static final String f46774i;

    /* renamed from: j */
    public static final String f46775j;

    /* renamed from: k */
    public static final String f46776k;

    /* renamed from: a */
    public final int f46777a;

    /* renamed from: b */
    public final int f46778b;

    /* renamed from: c */
    public final ComponentName f46779c;

    /* renamed from: d */
    public final String f46780d;

    /* renamed from: e */
    public final Bundle f46781e;

    static {
        String str = AbstractC5617G.f22445a;
        f46771f = Integer.toString(0, 36);
        f46772g = Integer.toString(1, 36);
        f46773h = Integer.toString(2, 36);
        f46774i = Integer.toString(3, 36);
        f46775j = Integer.toString(4, 36);
        f46776k = Integer.toString(5, 36);
    }

    public C11006A1(ComponentName componentName, int i8) {
        String packageName = componentName.getPackageName();
        Bundle bundle = Bundle.EMPTY;
        this.f46777a = i8;
        this.f46778b = 101;
        this.f46779c = componentName;
        this.f46780d = packageName;
        this.f46781e = bundle;
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: a */
    public final int mo17982a() {
        return this.f46777a;
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: b */
    public final boolean mo17983b() {
        return true;
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: c */
    public final ComponentName mo17984c() {
        return this.f46779c;
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: d */
    public final Object mo17985d() {
        return null;
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: e */
    public final String mo17986e() {
        ComponentName componentName = this.f46779c;
        return componentName == null ? "" : componentName.getClassName();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C11006A1)) {
            return false;
        }
        C11006A1 c11006a1 = (C11006A1) obj;
        int i8 = c11006a1.f46778b;
        int i9 = this.f46778b;
        if (i9 != i8) {
            return false;
        }
        if (i9 == 100) {
            return true;
        }
        if (i9 != 101) {
            return false;
        }
        return Objects.equals(this.f46779c, c11006a1.f46779c);
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: f */
    public final int mo17987f() {
        return 0;
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: g */
    public final Bundle mo17988g() {
        Bundle bundle = new Bundle();
        bundle.putBundle(f46771f, null);
        bundle.putInt(f46772g, this.f46777a);
        bundle.putInt(f46773h, this.f46778b);
        bundle.putParcelable(f46774i, this.f46779c);
        bundle.putString(f46775j, this.f46780d);
        bundle.putBundle(f46776k, this.f46781e);
        return bundle;
    }

    @Override // p396t3.InterfaceC11127x1
    public final int getType() {
        return this.f46778b != 101 ? 0 : 2;
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: h */
    public final MediaSession.Token mo17989h() {
        return null;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f46778b), this.f46779c, null);
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: q */
    public final Bundle mo17990q() {
        return new Bundle(this.f46781e);
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: s */
    public final String mo17991s() {
        return this.f46780d;
    }

    public final String toString() {
        return AbstractC0203L.m514o(new StringBuilder("SessionToken {legacy, uid="), this.f46777a, "}");
    }
}
