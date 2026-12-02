package p234b0;

/* renamed from: b0.q */
/* loaded from: classes.dex */
public final class C6296q extends AbstractC6295p {
    @Override // java.util.Iterator
    public final Object next() {
        int i8 = this.f25471o;
        this.f25471o = i8 + 2;
        Object[] objArr = this.f25469m;
        return new C6280a(objArr[i8], objArr[i8 + 1]);
    }
}
