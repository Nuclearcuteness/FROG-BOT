package p303j;

import android.os.Message;
import android.view.View;
import android.widget.CheckedTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.media3.p232ui.TrackSelectionView;
import java.util.ArrayList;
import java.util.HashMap;
import p172U1.C4708q0;
import p172U1.C4710r0;
import p172U1.C4720w0;
import p301i6.AbstractC8318Q;
import p341n.AbstractC10229a;
import p349o.C10319o;
import p358p.C10425X0;
import p419w3.C11738M;

/* renamed from: j.a */
/* loaded from: classes3.dex */
public final class ViewOnClickListenerC8857a implements View.OnClickListener {

    /* renamed from: m */
    public final /* synthetic */ int f37028m;

    /* renamed from: n */
    public final /* synthetic */ Object f37029n;

    public /* synthetic */ ViewOnClickListenerC8857a(int i8, Object obj) {
        this.f37028m = i8;
        this.f37029n = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        switch (this.f37028m) {
            case 0:
                C8862f c8862f = (C8862f) this.f37029n;
                Message obtain = (view != c8862f.f37048h || (message3 = c8862f.f37050j) == null) ? (view != c8862f.f37051k || (message2 = c8862f.f37053m) == null) ? (view != c8862f.f37054n || (message = c8862f.f37056p) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
                if (obtain != null) {
                    obtain.sendToTarget();
                }
                c8862f.f37039D.obtainMessage(1, c8862f.f37042b).sendToTarget();
                break;
            case 1:
                ((AbstractC10229a) this.f37029n).mo14677a();
                break;
            case 2:
                C10425X0 c10425x0 = ((Toolbar) this.f37029n).f24265a0;
                C10319o c10319o = c10425x0 == null ? null : c10425x0.f44403n;
                if (c10319o != null) {
                    c10319o.collapseActionView();
                    break;
                }
                break;
            default:
                TrackSelectionView trackSelectionView = (TrackSelectionView) this.f37029n;
                HashMap hashMap = trackSelectionView.f24963s;
                boolean z8 = true;
                if (view == trackSelectionView.f24959o) {
                    trackSelectionView.f24968x = true;
                    hashMap.clear();
                } else if (view == trackSelectionView.f24960p) {
                    trackSelectionView.f24968x = false;
                    hashMap.clear();
                } else {
                    trackSelectionView.f24968x = false;
                    Object tag = view.getTag();
                    tag.getClass();
                    C11738M c11738m = (C11738M) tag;
                    C4720w0 c4720w0 = c11738m.f49678a;
                    C4708q0 c4708q0 = c4720w0.f18698b;
                    C4710r0 c4710r0 = (C4710r0) hashMap.get(c4708q0);
                    int i8 = c11738m.f49679b;
                    if (c4710r0 == null) {
                        if (!trackSelectionView.f24965u && !hashMap.isEmpty()) {
                            hashMap.clear();
                        }
                        hashMap.put(c4708q0, new C4710r0(c4708q0, AbstractC8318Q.m13924t(Integer.valueOf(i8))));
                    } else {
                        ArrayList arrayList = new ArrayList(c4710r0.f18497b);
                        boolean isChecked = ((CheckedTextView) view).isChecked();
                        boolean z9 = trackSelectionView.f24964t && c4720w0.f18699c;
                        if (!z9 && (!trackSelectionView.f24965u || trackSelectionView.f24962r.size() <= 1)) {
                            z8 = false;
                        }
                        if (isChecked && z8) {
                            arrayList.remove(Integer.valueOf(i8));
                            if (arrayList.isEmpty()) {
                                hashMap.remove(c4708q0);
                            } else {
                                hashMap.put(c4708q0, new C4710r0(c4708q0, arrayList));
                            }
                        } else if (!isChecked) {
                            if (z9) {
                                arrayList.add(Integer.valueOf(i8));
                                hashMap.put(c4708q0, new C4710r0(c4708q0, arrayList));
                            } else {
                                hashMap.put(c4708q0, new C4710r0(c4708q0, AbstractC8318Q.m13924t(Integer.valueOf(i8))));
                            }
                        }
                    }
                }
                trackSelectionView.m10611a();
                break;
        }
    }
}
