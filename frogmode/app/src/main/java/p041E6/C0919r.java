package p041E6;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p204X6.InterfaceC5668a;
import p414v7.C11620u;

/* renamed from: E6.r */
/* loaded from: classes3.dex */
public final class C0919r implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public final /* synthetic */ int f3282m;

    /* renamed from: n */
    public int f3283n;

    /* renamed from: o */
    public final Object f3284o;

    public /* synthetic */ C0919r(int i8, Object obj) {
        this.f3282m = i8;
        this.f3284o = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3282m) {
            case 0:
                if (this.f3283n < ((byte[]) this.f3284o).length) {
                }
                break;
            case 1:
                if (this.f3283n < ((int[]) this.f3284o).length) {
                }
                break;
            case 2:
                if (this.f3283n < ((long[]) this.f3284o).length) {
                }
                break;
            case 3:
                if (this.f3283n < ((short[]) this.f3284o).length) {
                }
                break;
            case 4:
                if (this.f3283n < ((ViewGroup) this.f3284o).getChildCount()) {
                }
                break;
            default:
                if (this.f3283n > 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f3282m) {
            case 0:
                int i8 = this.f3283n;
                byte[] bArr = (byte[]) this.f3284o;
                if (i8 >= bArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f3283n));
                }
                this.f3283n = i8 + 1;
                return new C0918q(bArr[i8]);
            case 1:
                int i9 = this.f3283n;
                int[] iArr = (int[]) this.f3284o;
                if (i9 >= iArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f3283n));
                }
                this.f3283n = i9 + 1;
                return new C0921t(iArr[i9]);
            case 2:
                int i10 = this.f3283n;
                long[] jArr = (long[]) this.f3284o;
                if (i10 >= jArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f3283n));
                }
                this.f3283n = i10 + 1;
                return new C0923v(jArr[i10]);
            case 3:
                int i11 = this.f3283n;
                short[] sArr = (short[]) this.f3284o;
                if (i11 >= sArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f3283n));
                }
                this.f3283n = i11 + 1;
                return new C0926y(sArr[i11]);
            case 4:
                int i12 = this.f3283n;
                this.f3283n = i12 + 1;
                View childAt = ((ViewGroup) this.f3284o).getChildAt(i12);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
            default:
                C11620u c11620u = (C11620u) this.f3284o;
                int i13 = this.f3283n;
                this.f3283n = i13 - 1;
                return c11620u.f49200e[c11620u.f49198c - i13];
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f3282m) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                int i8 = this.f3283n - 1;
                this.f3283n = i8;
                ((ViewGroup) this.f3284o).removeViewAt(i8);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C0919r(C11620u c11620u) {
        this.f3282m = 5;
        this.f3284o = c11620u;
        this.f3283n = c11620u.f49198c;
    }
}
