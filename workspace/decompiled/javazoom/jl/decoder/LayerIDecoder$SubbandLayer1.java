/*
 * Decompiled with CFR 0.152.
 */
package javazoom.jl.decoder;

import java.util.logging.Level;
import java.util.logging.Logger;
import javazoom.jl.decoder.Bitstream;
import javazoom.jl.decoder.Crc16;
import javazoom.jl.decoder.DecoderException;
import javazoom.jl.decoder.Header;
import javazoom.jl.decoder.LayerIDecoder;
import javazoom.jl.decoder.LayerIDecoder$Subband;
import javazoom.jl.decoder.SynthesisFilter;

class LayerIDecoder$SubbandLayer1
extends LayerIDecoder$Subband {
    public static final float[] table_factor = new float[]{0.0f, 0.6666667f, 0.2857143f, 0.13333334f, 0.06451613f, 0.031746034f, 0.015748031f, 0.007843138f, 0.0039138943f, 0.0019550342f, 9.770396E-4f, 4.884005E-4f, 2.4417043E-4f, 1.2207776E-4f, 6.103702E-5f};
    public static final float[] table_offset = new float[]{0.0f, -0.6666667f, -0.85714287f, -0.93333334f, -0.9677419f, -0.984127f, -0.992126f, -0.99607843f, -0.99804306f, -0.9990225f, -0.9995115f, -0.9997558f, -0.9998779f, -0.99993896f, -0.9999695f};
    protected int subbandnumber;
    protected int samplenumber;
    protected int allocation;
    protected float scalefactor;
    protected int samplelength;
    protected float sample;
    protected float factor;
    protected float offset;

    public LayerIDecoder$SubbandLayer1(int var1) {
        this.subbandnumber = var1;
        this.samplenumber = 0;
    }

    @Override
    public void read_allocation(Bitstream var1, Header var2, Crc16 var3) {
        this.allocation = var1.get_bits(4);
        if (this.allocation == 15) {
            try {
                throw new DecoderException(514, (Throwable)null);
            }
            catch (DecoderException ex) {
                Logger.getLogger(LayerIDecoder$SubbandLayer1.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else {
            if (var3 != null) {
                var3.add_bits(this.allocation, 4);
            }
            if (this.allocation != 0) {
                this.samplelength = this.allocation + 1;
                this.factor = table_factor[this.allocation];
                this.offset = table_offset[this.allocation];
            }
        }
    }

    @Override
    public void read_scalefactor(Bitstream var1, Header var2) {
        if (this.allocation != 0) {
            this.scalefactor = LayerIDecoder.scalefactors[var1.get_bits(6)];
        }
    }

    @Override
    public boolean read_sampledata(Bitstream var1) {
        if (this.allocation != 0) {
            this.sample = var1.get_bits(this.samplelength);
        }
        if (++this.samplenumber == 12) {
            this.samplenumber = 0;
            return true;
        }
        return false;
    }

    @Override
    public boolean put_next_sample(int var1, SynthesisFilter var2, SynthesisFilter var3) {
        if (this.allocation != 0 && var1 != 2) {
            float var4 = (this.sample * this.factor + this.offset) * this.scalefactor;
            var2.input_sample(var4, this.subbandnumber);
        }
        return true;
    }
}

