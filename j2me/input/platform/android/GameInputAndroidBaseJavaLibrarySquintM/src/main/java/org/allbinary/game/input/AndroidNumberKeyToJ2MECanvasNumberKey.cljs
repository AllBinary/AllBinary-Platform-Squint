;; Generated Code Do Not Modify
;; package org.allbinary.game.input

(ns AndroidNumberKeyToJ2MECanvasNumberKey (:require-macros [JR]))

(JR/register 'AndroidNumberKeyToJ2MECanvasNumberKey nil '[])

(def jsv_androidtoJavaMicroEditionKeyMap (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_androidtoJavaMicroEditionKeyMap [] (JR/ensure-init jclinit-state jclinit) @jsv_androidtoJavaMicroEditionKeyMap)
(defn jstatic_set_androidtoJavaMicroEditionKeyMap [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_androidtoJavaMicroEditionKeyMap v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_androidtoJavaMicroEditionKeyMap (JR/anew "INT" 1 17))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_init_0 []
  (let [this nil]
        (JR/aset* (AndroidNumberKeyToJ2MECanvasNumberKey/jstatic_androidtoJavaMicroEditionKeyMap) (JR/sget 'KeyEvent "KEYCODE_0") (JR/sget 'Canvas "KEY_NUM0"))
        (JR/aset* (AndroidNumberKeyToJ2MECanvasNumberKey/jstatic_androidtoJavaMicroEditionKeyMap) (JR/sget 'KeyEvent "KEYCODE_1") (JR/sget 'Canvas "KEY_NUM1"))
        (JR/aset* (AndroidNumberKeyToJ2MECanvasNumberKey/jstatic_androidtoJavaMicroEditionKeyMap) (JR/sget 'KeyEvent "KEYCODE_2") (JR/sget 'Canvas "KEY_NUM2"))
        (JR/aset* (AndroidNumberKeyToJ2MECanvasNumberKey/jstatic_androidtoJavaMicroEditionKeyMap) (JR/sget 'KeyEvent "KEYCODE_3") (JR/sget 'Canvas "KEY_NUM3"))
        (JR/aset* (AndroidNumberKeyToJ2MECanvasNumberKey/jstatic_androidtoJavaMicroEditionKeyMap) (JR/sget 'KeyEvent "KEYCODE_4") (JR/sget 'Canvas "KEY_NUM4"))
        (JR/aset* (AndroidNumberKeyToJ2MECanvasNumberKey/jstatic_androidtoJavaMicroEditionKeyMap) (JR/sget 'KeyEvent "KEYCODE_5") (JR/sget 'Canvas "KEY_NUM5"))
        (JR/aset* (AndroidNumberKeyToJ2MECanvasNumberKey/jstatic_androidtoJavaMicroEditionKeyMap) (JR/sget 'KeyEvent "KEYCODE_6") (JR/sget 'Canvas "KEY_NUM6"))
        (JR/aset* (AndroidNumberKeyToJ2MECanvasNumberKey/jstatic_androidtoJavaMicroEditionKeyMap) (JR/sget 'KeyEvent "KEYCODE_7") (JR/sget 'Canvas "KEY_NUM7"))
        (JR/aset* (AndroidNumberKeyToJ2MECanvasNumberKey/jstatic_androidtoJavaMicroEditionKeyMap) (JR/sget 'KeyEvent "KEYCODE_8") (JR/sget 'Canvas "KEY_NUM8"))
        (JR/aset* (AndroidNumberKeyToJ2MECanvasNumberKey/jstatic_androidtoJavaMicroEditionKeyMap) (JR/sget 'KeyEvent "KEYCODE_9") (JR/sget 'Canvas "KEY_NUM9"))))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AndroidNumberKeyToJ2MECanvasNumberKey)] (jinit_0 o) o))

    
(defn jm_getKey_1 [p_key]
  (let [this nil l_key (volatile! p_key) l_value (volatile! nil)](JR/method
        (if (< @l_key (JR/alen (AndroidNumberKeyToJ2MECanvasNumberKey/jstatic_androidtoJavaMicroEditionKeyMap)))
            (do
            (vreset! l_value (JR/aget* (AndroidNumberKeyToJ2MECanvasNumberKey/jstatic_androidtoJavaMicroEditionKeyMap) @l_key))
            (if (not (== @l_value 0))
                (do
                (JR/jreturn @l_value)))))
        @l_key)))



