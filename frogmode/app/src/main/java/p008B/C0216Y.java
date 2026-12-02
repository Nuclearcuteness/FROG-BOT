package p008B;

import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;

/* renamed from: B.Y */
/* loaded from: classes3.dex */
public final class C0216Y implements InterfaceC0226e {

    /* renamed from: b */
    public static final C0216Y f759b = new C0216Y(0);

    /* renamed from: a */
    public final /* synthetic */ int f760a;

    public /* synthetic */ C0216Y(int i8) {
        this.f760a = i8;
    }

    @Override // p008B.InterfaceC0226e
    /* renamed from: a */
    public float mo534a() {
        switch (this.f760a) {
        }
        return 0;
    }

    @Override // p008B.InterfaceC0226e
    /* renamed from: b */
    public void mo535b(InterfaceC6447b interfaceC6447b, int i8, int[] iArr, EnumC6458m enumC6458m, int[] iArr2) {
        switch (this.f760a) {
            case 1:
                AbstractC0240l.m572c(iArr, iArr2, false);
                break;
            default:
                AbstractC0240l.m573d(i8, iArr, iArr2, false);
                break;
        }
    }

    public String toString() {
        switch (this.f760a) {
            case 1:
                return "AbsoluteArrangement#Left";
            case 2:
                return "AbsoluteArrangement#Right";
            default:
                return super.toString();
        }
    }
}
