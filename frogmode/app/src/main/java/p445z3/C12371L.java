package p445z3;

import android.os.Bundle;
import android.os.Parcelable;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: z3.L */
/* loaded from: classes3.dex */
public final class C12371L extends AbstractC12375P {

    /* renamed from: l */
    public final Class f52248l;

    public C12371L(Class cls) {
        super(true);
        if (!Parcelable.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException((cls + " does not implement Parcelable.").toString());
        }
        try {
            this.f52248l = Class.forName("[L" + cls.getName() + ';');
        } catch (ClassNotFoundException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: a */
    public final Object mo19608a(String str, Bundle bundle) {
        return (Parcelable[]) AbstractC10303E.m16466t(bundle, "bundle", str, "key", str);
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: b */
    public final String mo19609b() {
        return this.f52248l.getName();
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: d */
    public final Object mo19611d(String str) {
        throw new UnsupportedOperationException("Arrays don't support default values.");
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: e */
    public final void mo19612e(Bundle bundle, String str, Object obj) {
        Parcelable[] parcelableArr = (Parcelable[]) obj;
        AbstractC5444k.m9028h(str, "key");
        this.f52248l.cast(parcelableArr);
        bundle.putParcelableArray(str, parcelableArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C12371L.class.equals(obj.getClass())) {
            return false;
        }
        return AbstractC5444k.m9023c(this.f52248l, ((C12371L) obj).f52248l);
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: f */
    public final boolean mo19613f(Object obj, Object obj2) {
        return AbstractC1145n.m2263W((Parcelable[]) obj, (Parcelable[]) obj2);
    }

    public final int hashCode() {
        return this.f52248l.hashCode();
    }
}
