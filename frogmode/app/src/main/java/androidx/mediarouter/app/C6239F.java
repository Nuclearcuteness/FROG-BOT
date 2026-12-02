package androidx.mediarouter.app;

import android.view.KeyEvent;
import android.widget.SeekBar;
import java.util.Collections;
import p419w3.C11728C;
import p436y3.AbstractC12105q;
import p436y3.C12066A;
import p436y3.C12068C;
import p436y3.C12073H;
import p436y3.C12100l;
import p436y3.C12114z;

/* renamed from: androidx.mediarouter.app.F */
/* loaded from: classes3.dex */
public final class C6239F extends AbstractC12105q {

    /* renamed from: a */
    public final /* synthetic */ int f24993a;

    /* renamed from: b */
    public final /* synthetic */ KeyEvent.Callback f24994b;

    public /* synthetic */ C6239F(KeyEvent.Callback callback, int i8) {
        this.f24993a = i8;
        this.f24994b = callback;
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: a */
    public void mo10618a() {
        switch (this.f24993a) {
            case 1:
                ((C6252b) this.f24994b).m10648b();
                break;
        }
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: b */
    public void mo10619b() {
        switch (this.f24993a) {
            case 1:
                ((C6252b) this.f24994b).m10648b();
                break;
        }
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: c */
    public void mo10620c() {
        switch (this.f24993a) {
            case 1:
                ((C6252b) this.f24994b).m10648b();
                break;
        }
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: d */
    public void mo10621d(C12068C c12068c, C12066A c12066a) {
        switch (this.f24993a) {
            case 0:
                ((DialogC6247N) this.f24994b).m10643p();
                break;
            case 1:
                ((C6252b) this.f24994b).m10648b();
                break;
            case 2:
                ((DialogC6255e) this.f24994b).m10652j();
                break;
            case 4:
                ((DialogC6234A) this.f24994b).m10613i();
                break;
        }
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: e */
    public final void mo10622e(C12068C c12068c, C12066A c12066a) {
        C11728C m19225b;
        C12100l c12100l;
        switch (this.f24993a) {
            case 0:
                DialogC6247N dialogC6247N = (DialogC6247N) this.f24994b;
                if (c12066a == dialogC6247N.f25075u && C12066A.m19224a() != null) {
                    C12114z c12114z = c12066a.f50907a;
                    c12114z.getClass();
                    C12068C.m19243b();
                    for (C12066A c12066a2 : Collections.unmodifiableList(c12114z.f51117b)) {
                        if (!Collections.unmodifiableList(dialogC6247N.f25075u.f50927u).contains(c12066a2) && (m19225b = dialogC6247N.f25075u.m19225b(c12066a2)) != null && (c12100l = (C12100l) m19225b.f49597n) != null && c12100l.f51044d && !dialogC6247N.f25077w.contains(c12066a2)) {
                            dialogC6247N.m10644q();
                            dialogC6247N.m10642o();
                            break;
                        }
                    }
                }
                dialogC6247N.m10643p();
                break;
            case 1:
                ((C6252b) this.f24994b).m10648b();
                break;
            case 2:
                ((DialogC6255e) this.f24994b).m10652j();
                break;
            case 3:
                ((DialogC6269s) this.f24994b).m10678s(true);
                break;
            default:
                ((DialogC6234A) this.f24994b).m10613i();
                break;
        }
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: f */
    public void mo10623f(C12068C c12068c, C12066A c12066a) {
        switch (this.f24993a) {
            case 0:
                ((DialogC6247N) this.f24994b).m10643p();
                break;
            case 1:
                ((C6252b) this.f24994b).m10648b();
                break;
            case 2:
                ((DialogC6255e) this.f24994b).m10652j();
                break;
            case 4:
                ((DialogC6234A) this.f24994b).m10613i();
                break;
        }
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: g */
    public void mo10624g(C12066A c12066a) {
        switch (this.f24993a) {
            case 0:
                DialogC6247N dialogC6247N = (DialogC6247N) this.f24994b;
                dialogC6247N.f25075u = c12066a;
                dialogC6247N.m10644q();
                dialogC6247N.m10642o();
                break;
            case 1:
                ((C6252b) this.f24994b).m10648b();
                break;
            case 2:
                ((DialogC6255e) this.f24994b).dismiss();
                break;
            case 4:
                ((DialogC6234A) this.f24994b).dismiss();
                break;
        }
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: i */
    public void mo10625i() {
        switch (this.f24993a) {
            case 0:
                ((DialogC6247N) this.f24994b).m10643p();
                break;
            case 1:
                ((C6252b) this.f24994b).m10648b();
                break;
            case 3:
                ((DialogC6269s) this.f24994b).m10678s(false);
                break;
        }
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: k */
    public void mo10626k(C12066A c12066a) {
        AbstractC6238E abstractC6238E;
        KeyEvent.Callback callback = this.f24994b;
        switch (this.f24993a) {
            case 0:
                int i8 = DialogC6247N.f25040f0;
                DialogC6247N dialogC6247N = (DialogC6247N) callback;
                if (dialogC6247N.f25049I != c12066a && (abstractC6238E = (AbstractC6238E) dialogC6247N.f25048H.get(c12066a.f50909c)) != null) {
                    int i9 = abstractC6238E.f24989t.f50921o;
                    abstractC6238E.m10617q(i9 == 0);
                    abstractC6238E.f24991v.setProgress(i9);
                    break;
                }
                break;
            case 3:
                DialogC6269s dialogC6269s = (DialogC6269s) callback;
                SeekBar seekBar = (SeekBar) dialogC6269s.f25205d0.get(c12066a);
                int i10 = c12066a.f50921o;
                int i11 = DialogC6269s.f25174B0;
                if (seekBar != null && dialogC6269s.f25200Y != c12066a) {
                    seekBar.setProgress(i10);
                    break;
                }
                break;
        }
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: l */
    public void mo10627l(C12073H c12073h) {
        switch (this.f24993a) {
            case 1:
                boolean z8 = c12073h != null ? c12073h.f50937d.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
                C6252b c6252b = (C6252b) this.f24994b;
                if (c6252b.f25106r != z8) {
                    c6252b.f25106r = z8;
                    c6252b.refreshDrawableState();
                    break;
                }
                break;
        }
    }
}
