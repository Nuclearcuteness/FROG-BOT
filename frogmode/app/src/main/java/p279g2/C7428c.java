package p279g2;

import android.media.AudioManager;
import p109M4.C3057n0;
import p159S4.AbstractC4069E1;
import p172U1.C4681d;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p300i5.EnumC8050b;

/* renamed from: g2.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7428c implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: a */
    public final /* synthetic */ int f30555a;

    /* renamed from: b */
    public final /* synthetic */ Object f30556b;

    public /* synthetic */ C7428c(int i8, Object obj) {
        this.f30555a = i8;
        this.f30556b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i8) {
        EnumC8050b enumC8050b;
        switch (this.f30555a) {
            case 0:
                C7432e c7432e = (C7432e) this.f30556b;
                c7432e.getClass();
                if (i8 != -3 && i8 != -2) {
                    if (i8 == -1) {
                        c7432e.m12926b(-1);
                        c7432e.m12925a();
                        c7432e.m12927c(1);
                        break;
                    } else if (i8 == 1) {
                        c7432e.m12927c(2);
                        c7432e.m12926b(1);
                        break;
                    } else {
                        AbstractC4069E1.m7235u("Unknown focus change type: ", i8, "AudioFocusManager");
                        break;
                    }
                } else {
                    if (i8 != -2) {
                        C4681d c4681d = c7432e.f30567d;
                        if (!(c4681d != null && c4681d.f18308a == 1)) {
                            c7432e.m12927c(4);
                            break;
                        }
                    }
                    c7432e.m12926b(0);
                    c7432e.m12927c(3);
                    break;
                }
                break;
            default:
                if (i8 == -2) {
                    enumC8050b = EnumC8050b.f33887m;
                } else if (i8 == -1) {
                    enumC8050b = EnumC8050b.f33888n;
                } else if (i8 == 1) {
                    enumC8050b = EnumC8050b.f33889o;
                }
                C3057n0.f11008a.m5415e("EmbedWebView audio focus change=" + i8 + " action=" + enumC8050b);
                ((InterfaceC5042c) ((InterfaceC5122Z) this.f30556b).getValue()).mo350c(enumC8050b);
                break;
        }
    }
}
