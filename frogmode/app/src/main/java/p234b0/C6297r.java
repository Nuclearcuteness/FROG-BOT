package p234b0;

/* renamed from: b0.r */
/* loaded from: classes3.dex */
public final class C6297r extends AbstractC6295p {

    /* renamed from: p */
    public final /* synthetic */ int f25472p;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f25472p) {
            case 0:
                int i8 = this.f25471o;
                this.f25471o = i8 + 2;
                return this.f25469m[i8];
            default:
                int i9 = this.f25471o;
                this.f25471o = i9 + 2;
                return this.f25469m[i9 + 1];
        }
    }
}
