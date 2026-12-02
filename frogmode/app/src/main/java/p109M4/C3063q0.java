package p109M4;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: M4.q0 */
/* loaded from: classes3.dex */
public final class C3063q0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f11043q;

    /* renamed from: r */
    public final /* synthetic */ File f11044r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3063q0(Context context, File file, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11043q = context;
        this.f11044r = file;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C3063q0 c3063q0 = (C3063q0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c3063q0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3063q0(this.f11043q, this.f11044r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3069t0 c3069t0 = C3069t0.f11055a;
        Context context = this.f11043q;
        Uri m10285d = FileProvider.m10285d(context, this.f11044r, context.getPackageName() + ".fileprovider");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("application/zip");
        intent.putExtra("android.intent.extra.SUBJECT", "Frog Anime diagnostic report");
        intent.putExtra("android.intent.extra.TEXT", "Frog Anime diagnostic report attached.");
        intent.putExtra("android.intent.extra.STREAM", m10285d);
        intent.setClipData(ClipData.newUri(context.getContentResolver(), "Frog Anime diagnostics", m10285d));
        intent.addFlags(1);
        Intent createChooser = Intent.createChooser(intent, "Send diagnostics");
        if (!(context instanceof Activity)) {
            createChooser.addFlags(268435456);
        }
        context.startActivity(createChooser);
        return C0900B.f3255a;
    }
}
