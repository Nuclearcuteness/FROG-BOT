package p396t3;

/* renamed from: t3.T */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11042T implements InterfaceC11037Q {

    /* renamed from: m */
    public final /* synthetic */ int f46927m;

    /* renamed from: n */
    public final /* synthetic */ SurfaceHolderCallbackC11044U f46928n;

    public /* synthetic */ C11042T(SurfaceHolderCallbackC11044U surfaceHolderCallbackC11044U, int i8) {
        this.f46927m = i8;
        this.f46928n = surfaceHolderCallbackC11044U;
    }

    @Override // p396t3.InterfaceC11037Q
    /* renamed from: g */
    public final void mo320g(InterfaceC11095n interfaceC11095n, int i8) {
        switch (this.f46927m) {
            case 0:
                C11046V c11046v = this.f46928n.f46932m;
                interfaceC11095n.mo18234H0(c11046v.f46947c, i8, c11046v.f46970z);
                break;
            case 1:
                interfaceC11095n.mo18234H0(this.f46928n.f46932m.f46947c, i8, null);
                break;
            case 2:
                C11046V c11046v2 = this.f46928n.f46932m;
                interfaceC11095n.mo18234H0(c11046v2.f46947c, i8, c11046v2.f46970z);
                break;
            default:
                interfaceC11095n.mo18234H0(this.f46928n.f46932m.f46947c, i8, null);
                break;
        }
    }
}
