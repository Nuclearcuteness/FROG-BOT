package p119N6;

import java.io.Serializable;
import p008B.AbstractC0203L;
import p050F6.AbstractC1137f;
import p195W6.AbstractC5444k;

/* renamed from: N6.b */
/* loaded from: classes.dex */
public final class C3208b extends AbstractC1137f implements InterfaceC3207a, Serializable {

    /* renamed from: m */
    public final Enum[] f11574m;

    public C3208b(Enum[] enumArr) {
        AbstractC5444k.m9028h(enumArr, "entries");
        this.f11574m = enumArr;
    }

    @Override // p050F6.AbstractC1132a
    /* renamed from: a */
    public final int mo2237a() {
        return this.f11574m.length;
    }

    @Override // p050F6.AbstractC1132a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r42 = (Enum) obj;
        AbstractC5444k.m9028h(r42, "element");
        int ordinal = r42.ordinal();
        Enum[] enumArr = this.f11574m;
        AbstractC5444k.m9028h(enumArr, "<this>");
        return ((ordinal < 0 || ordinal >= enumArr.length) ? null : enumArr[ordinal]) == r42;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        Enum[] enumArr = this.f11574m;
        int length = enumArr.length;
        if (i8 < 0 || i8 >= length) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, length, "index: ", ", size: "));
        }
        return enumArr[i8];
    }

    @Override // p050F6.AbstractC1137f, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r42 = (Enum) obj;
        AbstractC5444k.m9028h(r42, "element");
        int ordinal = r42.ordinal();
        Enum[] enumArr = this.f11574m;
        AbstractC5444k.m9028h(enumArr, "<this>");
        if (((ordinal < 0 || ordinal >= enumArr.length) ? null : enumArr[ordinal]) == r42) {
            return ordinal;
        }
        return -1;
    }

    @Override // p050F6.AbstractC1137f, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r22 = (Enum) obj;
        AbstractC5444k.m9028h(r22, "element");
        return indexOf(r22);
    }
}
