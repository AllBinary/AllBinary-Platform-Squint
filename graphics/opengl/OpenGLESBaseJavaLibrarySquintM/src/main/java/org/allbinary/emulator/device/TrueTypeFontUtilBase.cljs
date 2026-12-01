;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot 
;;   
;; Generated Code Do Not Modify
;; package org.allbinary.emulator.device

(ns TrueTypeFontUtilBase (:require-macros [JR]))

(JR/register 'TrueTypeFontUtilBase nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :shortPattern nil)
  (JR/fdefault this :patternAsBytes nil)
  (JR/fdefault this :pattern nil)
  (JR/fdefault this :charArray nil)
  (JR/fdefault this :_characterWidth nil)
  (JR/fdefault this :characterArray nil)
  (JR/fdefault this :size 0)
  (JR/fdefault this :lastCapIndex 0)
  (JR/fdefault this :currentFont nil)
  (JR/fdefault this :scale 0)
  (JR/fdefault this :CELLS_PER_ROW 0)
  (JR/fdefault this :fontSize 0)
  (JR/fdefault this :baseCharWidth 0)
  (JR/fdefault this :cellSize 0)
  (JR/fdefault this :textureSize 0)
  (JR/fdefault this :actualCellsPerRow 0)
    (JR/fset this :patternAsBytes (JR/afrom "BYTE" 1 [32 48 49 50 51 52 53 54 55 56 57 65 66 32 32 32 67 68 69 70 71 72 73 74 75 76 77 78 79 32 32 32 80 81 82 83 84 85 86 87 88 89 90 97 98 32 32 32 99 100 101 102 103 104 105 106 107 108 109 110 111 32 32 32 112 113 114 115 116 117 118 119 120 121 122 46 63 32 32 32 33 36 37 96 (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 84)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 84)))) 34 (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 93)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 93)))) 94 38 42 40 32 32 32 41 95 43 45 61 91 93 123 125 59 39 35 58 32 32 32 64 126 44 47 60 62 92 124 (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 82)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 82)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 87)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 87))))]))
    (JR/fset this :pattern (JR/new-string (JR/fget this :patternAsBytes)))
    (JR/fset this :charArray (JR/afrom "SHORT" 1 [(int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x6f) (int 0x50) (int 0x56) (int 0x6b) (int 0x51) (int 0x52) (int 0x5a) (int 0x6a) (int 0x5c) (int 0x60) (int 0x5b) (int 0x62) (int 0x72) (int 0x63) (int 0x4b) (int 0x73) (int 0x1) (int 0x2) (int 0x3) (int 0x4) (int 0x5) (int 0x6) (int 0x7) (int 0x8) (int 0x9) (int 0xa) (int 0x6c) (int 0x69) (int 0x74) (int 0x64) (int 0x75) (int 0x4c) (int 0x70) (int 0xb) (int 0xc) (int 0x10) (int 0x11) (int 0x12) (int 0x13) (int 0x14) (int 0x15) (int 0x16) (int 0x17) (int 0x18) (int 0x19) (int 0x1a) (int 0x1b) (int 0x1c) (int 0x20) (int 0x21) (int 0x22) (int 0x23) (int 0x24) (int 0x25) (int 0x26) (int 0x27) (int 0x28) (int 0x29) (int 0x2a) (int 0x65) (int 0x76) (int 0x66) (int 0x59) (int 0x61) (int 0x53) (int 0x2b) (int 0x2c) (int 0x30) (int 0x31) (int 0x32) (int 0x33) (int 0x34) (int 0x35) (int 0x36) (int 0x37) (int 0x38) (int 0x39) (int 0x3a) (int 0x3b) (int 0x3c) (int 0x40) (int 0x41) (int 0x42) (int 0x43) (int 0x44) (int 0x45) (int 0x46) (int 0x47) (int 0x48) (int 0x49) (int 0x4a) (int 0x67) (int 0x77) (int 0x68) (int 0x71) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x58) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x7b) (int 0x0) (int 0x0) (int 0x55) (int 0x0) (int 0x79) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0) (int 0x0)]))
    (JR/fset this :_characterWidth (JR/anew "INT" 1 (JR/slength (JR/fget this :pattern))))
    (JR/fset this :characterArray (JR/anew "CHAR" 1 1))
    (JR/fset this :size (JR/slength (JR/fget this :pattern)))
    (JR/fset this :lastCapIndex (JR/invoke (JR/fget this :pattern) :jm_indexOf_1 \Z))
    (JR/fset this :currentFont (JR/scall 'Font :jm_getDefaultFont_0))
  this)

    
(defn jinit_1 [this p_scale]
  (let [ l_scale (volatile! p_scale) l_shortPattern (volatile! nil) l_shortPatterAsByteArray (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_shortPattern (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
        (if (JR/scall 'AvianUtil :jm_isAvian_0)
            (do
            (vreset! l_shortPatterAsByteArray (JR/afrom "BYTE" 1 [32 48 49 50 51 52 53 54 55 56 57 65 66 67 68 69 70 71 72 73 74 75 76 77 78 79 80 81 82 83 84 85 86 87 88 89 90 97 98 99 100 101 102 103 104 105 106 107 108 109 110 111 112 113 114 115 116 117 118 119 120 121 122 46 63 33 36 37 96 (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 84)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 84)))) 34 (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 93)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 93)))) 94 38 42 40 41 95 43 45 61 91 93 123 125 59 39 35 58 64 126 44 47 60 62 92 124 (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 82)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 82)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 87)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 87))))]))
            (vreset! l_shortPattern (JR/new-string @l_shortPatterAsByteArray)))
            (do
            (vreset! l_shortPatterAsByteArray (JR/afrom "BYTE" 1 [32 48 49 50 51 52 53 54 55 56 57 65 66 67 68 69 70 71 72 73 74 75 76 77 78 79 80 81 82 83 84 85 86 87 88 89 90 97 98 99 100 101 102 103 104 105 106 107 108 109 110 111 112 113 114 115 116 117 118 119 120 121 122 46 63 33 36 37 96 (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 84)))) 34 (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 93)))) 94 38 42 40 41 95 43 45 61 91 93 123 125 59 39 35 58 64 126 44 47 60 62 92 124 (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 82)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 62)))) (JR/i8 (int (JR/unchecked-negate (JR/c2i 87))))]))
            (vreset! l_shortPattern (JR/new-string @l_shortPatterAsByteArray))))
        (JR/fset this :shortPattern @l_shortPattern)
        (JR/fset this :scale @l_scale)
        (JR/fset this :CELLS_PER_ROW 16)
        (JR/fset this :fontSize (JR/imul (int (JR/unchecked-add 20 6)) (JR/fget this :scale)))
        (JR/fset this :baseCharWidth (int (JR/unchecked-add (JR/fget this :fontSize) (JR/imul 6 (JR/fget this :scale)))))
        (JR/fset this :cellSize (int (JR/unchecked-add (JR/fget this :fontSize) (JR/imul 6 (JR/fget this :scale)))))
        (JR/fset this :textureSize (JR/invoke this :jm_getAsTextureSize_1 (JR/imul (JR/fget this :CELLS_PER_ROW) (JR/fget this :cellSize))))
        (JR/fset this :actualCellsPerRow (JR/idiv (JR/fget this :textureSize) (JR/fget this :cellSize))))
  this)

(defn jnew_1 [p_scale ]
  (let [o (JR/alloc 'TrueTypeFontUtilBase)] (jinit_1 o p_scale) o))

    
(defn jm_getAsTextureSize_1 [this p_textureSize]
  (let [ l_textureSize (volatile! p_textureSize)]
        (if (<= @l_textureSize 64)
            (do
            (vreset! l_textureSize 64))
            (if (<= @l_textureSize 128)
            (do
            (vreset! l_textureSize 128))
            (if (<= @l_textureSize 256)
            (do
            (vreset! l_textureSize 256))
            (if (<= @l_textureSize 512)
            (do
            (vreset! l_textureSize 512))
            (if (<= @l_textureSize 1024)
            (do
            (vreset! l_textureSize 1024)))))))
        @l_textureSize))
(JR/signature 'TrueTypeFontUtilBase :jm_getAsTextureSize_1 "I" 'jm_getAsTextureSize_1)

    
(defn jm_getCellSize_1 [this p_cellSize]
  (let [ l_cellSize (volatile! p_cellSize)]
        (if (<= @l_cellSize 16)
            (do
            (vreset! l_cellSize 16))
            (if (<= @l_cellSize 32)
            (do
            (vreset! l_cellSize 32))
            (if (<= @l_cellSize 64)
            (do
            (vreset! l_cellSize 64))
            (if (<= @l_cellSize 128)
            (do
            (vreset! l_cellSize 128))
            (if (<= @l_cellSize 256)
            (do
            (vreset! l_cellSize 256)))))))
        @l_cellSize))
(JR/signature 'TrueTypeFontUtilBase :jm_getCellSize_1 "I" 'jm_getCellSize_1)

    
(defn jm_getYOffset_0 [this]
  (let []
        (JR/imul (int (JR/unchecked-subtract (JR/fget this :scale) 1)) (JR/fget this :cellSize))))



