package p159S4;

import com.anilili.data.model.EpisodeMetadata;
import java.util.Comparator;
import p442z0.AbstractC12295c;

/* renamed from: S4.I0 */
/* loaded from: classes3.dex */
public final class C4080I0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return AbstractC12295c.m19535l(Double.valueOf(((EpisodeMetadata) obj).getNumber()), Double.valueOf(((EpisodeMetadata) obj2).getNumber()));
    }
}
