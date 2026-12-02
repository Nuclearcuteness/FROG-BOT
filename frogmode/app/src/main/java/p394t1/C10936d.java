package p394t1;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;
import p188W.AbstractC5147m;

/* renamed from: t1.d */
/* loaded from: classes3.dex */
public final class C10936d implements InterfaceC10934c, InterfaceC10938e {

    /* renamed from: m */
    public final /* synthetic */ int f46549m = 0;

    /* renamed from: n */
    public ClipData f46550n;

    /* renamed from: o */
    public int f46551o;

    /* renamed from: p */
    public int f46552p;

    /* renamed from: q */
    public Uri f46553q;

    /* renamed from: r */
    public Bundle f46554r;

    public /* synthetic */ C10936d() {
    }

    @Override // p394t1.InterfaceC10934c
    /* renamed from: F */
    public void mo16611F(int i8) {
        this.f46552p = i8;
    }

    @Override // p394t1.InterfaceC10934c
    /* renamed from: b */
    public C10940f mo16630b() {
        return new C10940f(new C10936d(this));
    }

    @Override // p394t1.InterfaceC10938e
    /* renamed from: i */
    public ClipData mo16633i() {
        return this.f46550n;
    }

    @Override // p394t1.InterfaceC10934c
    /* renamed from: m */
    public void mo16635m(Bundle bundle) {
        this.f46554r = bundle;
    }

    @Override // p394t1.InterfaceC10938e
    /* renamed from: p */
    public int mo16636p() {
        return this.f46552p;
    }

    @Override // p394t1.InterfaceC10938e
    /* renamed from: s */
    public ContentInfo mo16637s() {
        return null;
    }

    public String toString() {
        String str;
        switch (this.f46549m) {
            case 1:
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.f46550n.getDescription());
                sb.append(", source=");
                int i8 = this.f46551o;
                sb.append(i8 != 0 ? i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? i8 != 5 ? String.valueOf(i8) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb.append(", flags=");
                int i9 = this.f46552p;
                sb.append((i9 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i9));
                Uri uri = this.f46553q;
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return AbstractC5147m.m8448s(sb, this.f46554r != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    @Override // p394t1.InterfaceC10934c
    /* renamed from: u */
    public void mo16639u(Uri uri) {
        this.f46553q = uri;
    }

    @Override // p394t1.InterfaceC10938e
    /* renamed from: x */
    public int mo16640x() {
        return this.f46551o;
    }

    public C10936d(C10936d c10936d) {
        ClipData clipData = c10936d.f46550n;
        clipData.getClass();
        this.f46550n = clipData;
        int i8 = c10936d.f46551o;
        if (i8 < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
        }
        if (i8 > 5) {
            Locale locale2 = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
        }
        this.f46551o = i8;
        int i9 = c10936d.f46552p;
        if ((i9 & 1) == i9) {
            this.f46552p = i9;
            this.f46553q = c10936d.f46553q;
            this.f46554r = c10936d.f46554r;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i9) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }
}
