package p239b5;

import android.content.ActivityNotFoundException;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p260e.C6922j;

/* renamed from: b5.Y */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6373Y implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f25762m;

    /* renamed from: n */
    public final /* synthetic */ C6922j f25763n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f25764o;

    public /* synthetic */ C6373Y(C6922j c6922j, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f25762m = i8;
        this.f25763n = c6922j;
        this.f25764o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f25762m) {
            case 0:
                C6922j c6922j = this.f25763n;
                InterfaceC5122Z interfaceC5122Z = this.f25764o;
                interfaceC5122Z.setValue(null);
                try {
                    c6922j.m12217t0("image/*");
                } catch (ActivityNotFoundException unused) {
                    interfaceC5122Z.setValue("This TV has no way to browse its files. Send a photo from your phone instead.");
                }
                break;
            case 1:
                C6922j c6922j2 = this.f25763n;
                InterfaceC5122Z interfaceC5122Z2 = this.f25764o;
                interfaceC5122Z2.setValue(null);
                try {
                    c6922j2.m12217t0("image/*");
                } catch (ActivityNotFoundException unused2) {
                    interfaceC5122Z2.setValue("This TV has no way to browse its files. Send a photo from your phone instead.");
                }
                break;
            case 2:
                try {
                    this.f25763n.m12217t0(new String[]{"audio/*", "application/ogg"});
                } catch (ActivityNotFoundException unused3) {
                    this.f25764o.setValue("This device has no file picker. You can connect a media server below.");
                }
                break;
            default:
                try {
                    this.f25763n.m12217t0(new String[]{"audio/*", "application/ogg"});
                } catch (ActivityNotFoundException unused4) {
                    this.f25764o.setValue("Connect a music library in Settings on this device.");
                }
                break;
        }
        return C0900B.f3255a;
    }
}
