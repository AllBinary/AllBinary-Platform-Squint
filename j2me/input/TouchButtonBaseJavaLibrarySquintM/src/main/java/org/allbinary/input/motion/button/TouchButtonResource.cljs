;; 
;; To change this license header, choose License Headers in Project Properties. 
;; To change this template file, choose Tools | Templates 
;; and open the template in the editor.  
;; Generated Code Do Not Modify
;; package org.allbinary.input.motion.button

(ns TouchButtonResource (:require-macros [JR]))

(JR/register 'TouchButtonResource nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :RESOURCE nil)
  (JR/fdefault this :HINT nil)
  this)

    
(defn jinit_2 [this p_resource p_hint]
  (let [ l_resource (volatile! p_resource) l_hint (volatile! p_hint)]
    nil (jinitfields this)
        (JR/fset this :RESOURCE @l_resource)
        (JR/fset this :HINT @l_hint))
  this)

(defn jnew_2 [p_resource p_hint ]
  (let [o (JR/alloc 'TouchButtonResource)] (jinit_2 o p_resource p_hint) o))



