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
;; package org.allbinary.input

(ns KeyUtil (:require-macros [JR]))

(JR/register 'KeyUtil nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'KeyUtil)] (jinit_0 o) o))

    
(defn jm_isNormallyDisplayed_1 [p_keyCode]
  (let [this nil l_keyCode (volatile! p_keyCode)](JR/method
        (let [jswitch @l_keyCode]
            (cond
            (or (JR/case-eq jswitch java.awt.event.KeyEvent/VK_SPACE) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_COMMA) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_MINUS) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_PERIOD) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_SLASH) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_0) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_1) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_2) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_3) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_4) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_5) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_6) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_7) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_8) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_9) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_SEMICOLON) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_EQUALS) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_A) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_B) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_C) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_D) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_E) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_F) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_G) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_H) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_I) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_J) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_K) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_L) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_M) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_N) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_O) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_P) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_Q) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_R) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_S) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_T) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_U) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_V) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_W) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_X) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_Y) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_Z) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_OPEN_BRACKET) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_BACK_SLASH) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_CLOSE_BRACKET) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_NUMPAD0) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_NUMPAD1) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_NUMPAD2) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_NUMPAD3) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_NUMPAD4) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_NUMPAD5) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_NUMPAD6) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_NUMPAD7) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_NUMPAD8) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_NUMPAD9) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_MULTIPLY) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_ADD) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_SEPARATER) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_SUBTRACT) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_DECIMAL) (JR/case-eq jswitch java.awt.event.KeyEvent/VK_DIVIDE)) (do
                (JR/jreturn true))
            :else (do
                (JR/jreturn false)))))))



