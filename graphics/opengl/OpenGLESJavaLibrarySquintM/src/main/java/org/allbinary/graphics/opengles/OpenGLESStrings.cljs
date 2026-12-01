;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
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
;; package org.allbinary.graphics.opengles

(ns OpenGLESStrings (:require-macros [JR]))

(JR/register 'OpenGLESStrings nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLESStrings)] (jinit_0 o) o))

    
(defn jm_set_1 [this p_gl]
  (let [ l_gl (volatile! p_gl)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLESStrings :jm_set_1 "Ljavax/microedition/khronos/opengles/GL10;" 'jm_set_1)

    
(defn jm_initFont_3 [this p_gl p_width p_height]
  (let [ l_gl (volatile! p_gl) l_width (volatile! p_width) l_height (volatile! p_height)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLESStrings :jm_initFont_3 "Ljavax/microedition/khronos/opengles/GL10;II" 'jm_initFont_3)

    
(defn jm_update_3 [this p_gl p_width p_height]
  (let [ l_gl (volatile! p_gl) l_width (volatile! p_width) l_height (volatile! p_height)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLESStrings :jm_update_3 "Ljavax/microedition/khronos/opengles/GL10;II" 'jm_update_3)

    
(defn jm_drawChar_6 [this p_gl p_graphics p_character p_x p_y p_anchor]
  (let [ l_gl (volatile! p_gl) l_graphics (volatile! p_graphics) l_character (volatile! p_character) l_x (volatile! p_x) l_y (volatile! p_y) l_anchor (volatile! p_anchor)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLESStrings :jm_drawChar_6 "Ljavax/microedition/khronos/opengles/GL10;Ljavax/microedition/lcdui/Graphics;CIII" 'jm_drawChar_6)

    
(defn jm_drawChars_8 [this p_gl p_graphics p_data p_offset p_length p_x p_y p_anchor]
  (let [ l_gl (volatile! p_gl) l_graphics (volatile! p_graphics) l_data (volatile! p_data) l_offset (volatile! p_offset) l_length (volatile! p_length) l_x (volatile! p_x) l_y (volatile! p_y) l_anchor (volatile! p_anchor)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLESStrings :jm_drawChars_8 "Ljavax/microedition/khronos/opengles/GL10;Ljavax/microedition/lcdui/Graphics;[CIIIII" 'jm_drawChars_8)

    
(defn jm_drawString_6 [this p_gl p_graphics p_string p_x p_y p_anchor]
  (let [ l_gl (volatile! p_gl) l_graphics (volatile! p_graphics) l_string (volatile! p_string) l_x (volatile! p_x) l_y (volatile! p_y) l_anchor (volatile! p_anchor)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLESStrings :jm_drawString_6 "Ljavax/microedition/khronos/opengles/GL10;Ljavax/microedition/lcdui/Graphics;Ljava/lang/String;III" 'jm_drawString_6)

    
(defn jm_drawSubstring_8 [this p_gl p_graphics p_string p_offset p_len p_x p_y p_anchor]
  (let [ l_gl (volatile! p_gl) l_graphics (volatile! p_graphics) l_string (volatile! p_string) l_offset (volatile! p_offset) l_len (volatile! p_len) l_x (volatile! p_x) l_y (volatile! p_y) l_anchor (volatile! p_anchor)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLESStrings :jm_drawSubstring_8 "Ljavax/microedition/khronos/opengles/GL10;Ljavax/microedition/lcdui/Graphics;Ljava/lang/String;IIIII" 'jm_drawSubstring_8)

    
(defn jm_charWidth_1 [this p_ch]
  (let [ l_ch (volatile! p_ch)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLESStrings :jm_charWidth_1 "C" 'jm_charWidth_1)

    
(defn jm_charsWidth_3 [this p_ch p_offset p_length]
  (let [ l_ch (volatile! p_ch) l_offset (volatile! p_offset) l_length (volatile! p_length)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLESStrings :jm_charsWidth_3 "[CII" 'jm_charsWidth_3)

    
(defn jm_stringWidth_1 [this p_string]
  (let [ l_string (volatile! p_string)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLESStrings :jm_stringWidth_1 "Ljava/lang/String;" 'jm_stringWidth_1)

    
(defn jm_stringWidth_3 [this p_string p_offset p_len]
  (let [ l_string (volatile! p_string) l_offset (volatile! p_offset) l_len (volatile! p_len)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLESStrings :jm_stringWidth_3 "Ljava/lang/String;II" 'jm_stringWidth_3)



