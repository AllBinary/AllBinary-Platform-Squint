;; Generated Code Do Not Modify
;; package org.allbinary.game.input

(ns AndroidAPI12KeyFactory (:require-macros [JR]))

(JR/register 'AndroidAPI12KeyFactory 'AndroidAPI9KeyFactory '[])

(def jsv_instance12 (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance12 [] (JR/ensure-init jclinit-state jclinit) @jsv_instance12)
(defn jstatic_set_instance12 [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance12 v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance12 (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getAPI12Instance_0 []
  (let [this nil]
        (if (JR/eq (AndroidAPI12KeyFactory/jstatic_instance12) (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
            (do
            (AndroidAPI12KeyFactory/jstatic_set_instance12 (AndroidAPI12KeyFactory/jnew_0))))
        (AndroidAPI12KeyFactory/jstatic_instance12)))

    
(defn jinit_0 [this]
  (let []
    (AndroidAPI9KeyFactory/jinit_0 this) (jinitfields this)
        (JR/fset this :KEYCODE_BUTTON_1 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_1") "BUTTON 1"))
        (JR/fset this :KEYCODE_BUTTON_10 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_10") "BUTTON 10"))
        (JR/fset this :KEYCODE_BUTTON_11 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_11") "BUTTON 11"))
        (JR/fset this :KEYCODE_BUTTON_12 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_12") "BUTTON 12"))
        (JR/fset this :KEYCODE_BUTTON_13 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_13") "BUTTON 13"))
        (JR/fset this :KEYCODE_BUTTON_14 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_14") "BUTTON 14"))
        (JR/fset this :KEYCODE_BUTTON_15 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_15") "BUTTON 15"))
        (JR/fset this :KEYCODE_BUTTON_16 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_16") "BUTTON 16"))
        (JR/fset this :KEYCODE_BUTTON_2 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_2") "BUTTON 2"))
        (JR/fset this :KEYCODE_BUTTON_3 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_3") "BUTTON 3"))
        (JR/fset this :KEYCODE_BUTTON_4 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_4") "BUTTON 4"))
        (JR/fset this :KEYCODE_BUTTON_5 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_5") "BUTTON 5"))
        (JR/fset this :KEYCODE_BUTTON_6 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_6") "BUTTON 6"))
        (JR/fset this :KEYCODE_BUTTON_7 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_7") "BUTTON 7"))
        (JR/fset this :KEYCODE_BUTTON_8 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_8") "BUTTON 8"))
        (JR/fset this :KEYCODE_BUTTON_9 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_9") "BUTTON 9")))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AndroidAPI12KeyFactory)] (jinit_0 o) o))



