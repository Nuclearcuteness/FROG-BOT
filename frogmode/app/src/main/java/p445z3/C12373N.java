package p445z3;

import android.os.Bundle;
import java.io.Serializable;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: z3.N */
/* loaded from: classes3.dex */
public final class C12373N extends AbstractC12375P {

    /* renamed from: l */
    public final Class f52250l;

    public C12373N(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }
        try {
            this.f52250l = Class.forName("[L" + cls.getName() + ';');
        } catch (ClassNotFoundException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: a */
    public final Object mo19608a(String str, Bundle bundle) {
        return (Serializable[]) AbstractC10303E.m16466t(bundle, "bundle", str, "key", str);
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: b */
    public final String mo19609b() {
        return this.f52250l.getName();
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: d */
    public final Object mo19611d(String str) {
        throw new UnsupportedOperationException("Arrays don't support default values.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Serializable, java.io.Serializable[], java.lang.Object] */
    @Override // p445z3.AbstractC12375P
    /* renamed from: e */
    public final void mo19612e(Bundle bundle, String str, Object obj) {
        ?? r42 = (Serializable[]) obj;
        AbstractC5444k.m9028h(str, "key");
        this.f52250l.cast(r42);
        bundle.putSerializable(str, r42);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C12373N.class.equals(obj.getClass())) {
            return false;
        }
        return AbstractC5444k.m9023c(this.f52250l, ((C12373N) obj).f52250l);
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: f */
    public final boolean mo19613f(Object obj, Object obj2) {
        return AbstractC1145n.m2263W((Serializable[]) obj, (Serializable[]) obj2);
    }

    public final int hashCode() {
        return this.f52250l.hashCode();
    }
}
