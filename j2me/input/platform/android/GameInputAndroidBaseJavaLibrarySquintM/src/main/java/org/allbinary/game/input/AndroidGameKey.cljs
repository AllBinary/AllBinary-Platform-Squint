;; Generated Code Do Not Modify
;; package org.allbinary.game.input

(ns AndroidGameKey (:require-macros [JR]))

(JR/register 'AndroidGameKey 'Input '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_2 [this p_keyCode p_name]
  (let [ l_keyCode (volatile! p_keyCode) l_name (volatile! p_name) l_inputFactory (volatile! nil)]
        (Input/jinit_2 this @l_keyCode @l_name) (jinitfields this)
        (vreset! l_inputFactory (JR/scall 'InputFactory :jm_getInstance_0))
        (JR/aset* (JR/fget @l_inputFactory :inputIntegerArray) (JR/invoke this :jm_getId_0) this))
  this)

(defn jnew_2 [p_keyCode p_name ]
  (let [o (JR/alloc 'AndroidGameKey)] (jinit_2 o p_keyCode p_name) o))

    
(defn jm_toString_0 [this]
  (let []
        (str (JR/s "AndroidGameKey: ") (JR/s (JR/invoke-super 'Input this :jm_toString_0)))))

    
(defn jm_getString_1 [p_keyCode]
  (let [this nil l_keyCode (volatile! p_keyCode) l_input (volatile! nil)]
        (vreset! l_input (JR/invoke (JR/scall 'InputFactory :jm_getInstance_0) :jm_getInstanceById_1 @l_keyCode))
        (if (some? @l_input)
            (do
            (JR/invoke @l_input :jm_getName_0))
            (do
            (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))))



