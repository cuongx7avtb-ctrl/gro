/*
 * Decompiled with CFR 0.152.
 */
package javazoom.jl.decoder;

import javazoom.jl.decoder.FrameDecoder;
import javazoom.jl.decoder.LayerIDecoder;
import javazoom.jl.decoder.LayerIIDecoder$SubbandLayer2;
import javazoom.jl.decoder.LayerIIDecoder$SubbandLayer2IntensityStereo;
import javazoom.jl.decoder.LayerIIDecoder$SubbandLayer2Stereo;

public class LayerIIDecoder
extends LayerIDecoder
implements FrameDecoder {
    @Override
    protected void createSubbands() {
        if (this.mode == 3) {
            for (int var1 = 0; var1 < this.num_subbands; ++var1) {
                this.subbands[var1] = new LayerIIDecoder$SubbandLayer2(var1);
            }
        } else if (this.mode == 1) {
            int var1;
            for (var1 = 0; var1 < this.header.intensity_stereo_bound(); ++var1) {
                this.subbands[var1] = new LayerIIDecoder$SubbandLayer2Stereo(var1);
            }
            while (var1 < this.num_subbands) {
                this.subbands[var1] = new LayerIIDecoder$SubbandLayer2IntensityStereo(var1);
                ++var1;
            }
        } else {
            for (int var1 = 0; var1 < this.num_subbands; ++var1) {
                this.subbands[var1] = new LayerIIDecoder$SubbandLayer2Stereo(var1);
            }
        }
    }

    @Override
    protected void readScaleFactorSelection() {
        for (int var1 = 0; var1 < this.num_subbands; ++var1) {
            ((LayerIIDecoder$SubbandLayer2)this.subbands[var1]).read_scalefactor_selection(this.stream, this.crc);
        }
    }
}

