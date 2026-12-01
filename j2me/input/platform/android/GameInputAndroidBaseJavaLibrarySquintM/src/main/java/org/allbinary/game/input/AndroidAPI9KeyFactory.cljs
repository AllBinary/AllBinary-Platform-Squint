;; Generated Code Do Not Modify
;; package org.allbinary.game.input

(ns AndroidAPI9KeyFactory (:require-macros [JR]))

(JR/register 'AndroidAPI9KeyFactory 'AndroidKeyFactory '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (if (JR/eq (AndroidAPI9KeyFactory/jstatic_instance) (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
            (do
            (AndroidAPI9KeyFactory/jstatic_set_instance (AndroidAPI9KeyFactory/jnew_0))))
        (AndroidAPI9KeyFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    (AndroidKeyFactory/jinit_0 this) (jinitfields this)
        (JR/fset this :KEYCODE_BUTTON_L1 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_L1") "BUTTON L1"))
        (JR/fset this :KEYCODE_BUTTON_R1 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_R1") "BUTTON R1"))
        (JR/fset this :KEYCODE_BUTTON_THUMBR (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_THUMBR") "BUTTON THUMBR"))
        (JR/fset this :KEYCODE_BUTTON_THUMBL (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_THUMBL") "BUTTON THUMBL"))
        (JR/fset this :KEYCODE_BUTTON_START (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_START") "BUTTON START"))
        (JR/fset this :KEYCODE_BUTTON_MODE (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_MODE") "BUTTON MODE"))
        (JR/fset this :KEYCODE_BUTTON_B (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_B") "BUTTON B"))
        (JR/fset this :KEYCODE_BUTTON_A (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_A") "BUTTON A"))
        (JR/fset this :KEYCODE_BUTTON_X (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_X") "BUTTON X"))
        (JR/fset this :KEYCODE_BUTTON_Y (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_Y") "BUTTON Y"))
        (JR/fset this :KEYCODE_BUTTON_L2 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_L2") "BUTTON L2"))
        (JR/fset this :KEYCODE_BUTTON_R2 (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_R2") "BUTTON R2"))
        (JR/fset this :KEYCODE_BUTTON_SELECT (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_SELECT") "BUTTON SELECT"))
        (JR/fset this :KEYCODE_BUTTON_C (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_C") "BUTTON C"))
        (JR/fset this :KEYCODE_BUTTON_Z (AndroidGameKey/jnew_2 (JR/sget 'KeyEvent "KEYCODE_BUTTON_Z") "BUTTON Z")))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AndroidAPI9KeyFactory)] (jinit_0 o) o))



