package p445z3;

import android.os.Bundle;
import java.io.Serializable;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: z3.O */
/* loaded from: classes3.dex */
public class C12374O extends AbstractC12375P {

    /* renamed from: l */
    public final Class f52251l;

    public C12374O(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }
        if (!cls.isEnum()) {
            this.f52251l = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " is an Enum. You should use EnumType instead.").toString());
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: a */
    public final Object mo19608a(String str, Bundle bundle) {
        return (Serializable) AbstractC10303E.m16466t(bundle, "bundle", str, "key", str);
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: b */
    public String mo19609b() {
        return this.f52251l.getName();
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: e */
    public final void mo19612e(Bundle bundle, String str, Object obj) {
        Serializable serializable = (Serializable) obj;
        AbstractC5444k.m9028h(str, "key");
        AbstractC5444k.m9028h(serializable, "value");
        this.f52251l.cast(serializable);
        bundle.putSerializable(str, serializable);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12374O)) {
            return false;
        }
        return AbstractC5444k.m9023c(this.f52251l, ((C12374O) obj).f52251l);
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Serializable mo19611d(String str) {
        throw new UnsupportedOperationException("Serializables don't support default values.");
    }

    public final int hashCode() {
        return this.f52251l.hashCode();
    }

    public C12374O(Class cls, int i8) {
        super(false);
        if (Serializable.class.isAssignableFrom(cls)) {
            this.f52251l = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
    }
}
