package androidx.compose.p231ui.input.pointer;

import java.util.Arrays;
import p009B0.C0283N;
import p062H0.AbstractC1368Y;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;

/* loaded from: classes.dex */
public final class SuspendPointerInputElement extends AbstractC1368Y {

    /* renamed from: m */
    public final Object f24539m;

    /* renamed from: n */
    public final Object f24540n;

    /* renamed from: o */
    public final Object[] f24541o;

    /* renamed from: p */
    public final InterfaceC5044e f24542p;

    public SuspendPointerInputElement(Object obj, Object obj2, Object[] objArr, InterfaceC5044e interfaceC5044e, int i8) {
        obj = (i8 & 1) != 0 ? null : obj;
        obj2 = (i8 & 2) != 0 ? null : obj2;
        objArr = (i8 & 4) != 0 ? null : objArr;
        this.f24539m = obj;
        this.f24540n = obj2;
        this.f24541o = objArr;
        this.f24542p = interfaceC5044e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        if (!AbstractC5444k.m9023c(this.f24539m, suspendPointerInputElement.f24539m) || !AbstractC5444k.m9023c(this.f24540n, suspendPointerInputElement.f24540n)) {
            return false;
        }
        Object[] objArr = this.f24541o;
        if (objArr != null) {
            Object[] objArr2 = suspendPointerInputElement.f24541o;
            if (objArr2 == null || !Arrays.equals(objArr, objArr2)) {
                return false;
            }
        } else if (suspendPointerInputElement.f24541o != null) {
            return false;
        }
        return this.f24542p == suspendPointerInputElement.f24542p;
    }

    public final int hashCode() {
        Object obj = this.f24539m;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f24540n;
        int hashCode2 = (hashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.f24541o;
        return this.f24542p.hashCode() + ((hashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C0283N(this.f24539m, this.f24540n, this.f24541o, this.f24542p);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0283N c0283n = (C0283N) abstractC7737p;
        Object obj = c0283n.f928z;
        Object obj2 = this.f24539m;
        boolean z8 = !AbstractC5444k.m9023c(obj, obj2);
        c0283n.f928z = obj2;
        Object obj3 = c0283n.f919A;
        Object obj4 = this.f24540n;
        if (!AbstractC5444k.m9023c(obj3, obj4)) {
            z8 = true;
        }
        c0283n.f919A = obj4;
        Object[] objArr = c0283n.f920B;
        Object[] objArr2 = this.f24541o;
        if (objArr != null && objArr2 == null) {
            z8 = true;
        }
        if (objArr == null && objArr2 != null) {
            z8 = true;
        }
        boolean z9 = (objArr == null || objArr2 == null || Arrays.equals(objArr2, objArr)) ? z8 : true;
        c0283n.f920B = objArr2;
        if (z9) {
            c0283n.m628A0();
        }
        c0283n.f921C = this.f24542p;
    }
}
