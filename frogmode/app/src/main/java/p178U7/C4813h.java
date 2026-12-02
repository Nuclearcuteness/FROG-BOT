package p178U7;

import p169T7.AbstractC4587d;

/* renamed from: U7.h */
/* loaded from: classes3.dex */
public final class C4813h {

    /* renamed from: b */
    public final String f19071b;

    /* renamed from: a */
    public StringBuilder f19070a = AbstractC4814i.m7970c();

    /* renamed from: c */
    public boolean f19072c = true;

    public C4813h(String str) {
        this.f19071b = str;
    }

    /* renamed from: a */
    public final void m7966a(CharSequence charSequence) {
        AbstractC4587d.m7631I(this.f19070a);
        if (!this.f19072c) {
            this.f19070a.append(this.f19071b);
        }
        this.f19070a.append((Object) charSequence);
        this.f19072c = false;
    }

    /* renamed from: b */
    public final String m7967b() {
        String m7980m = AbstractC4814i.m7980m(this.f19070a);
        this.f19070a = null;
        return m7980m;
    }
}
