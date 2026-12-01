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
;; package org.allbinary.graphics.j2me.workarea.tools

(ns MouseStrings (:require-macros [JR]))

(JR/register 'MouseStrings nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (MouseStrings/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :MOUSE_PRESSED nil)
  (JR/fdefault this :MOUSE_RELEASED nil)
  (JR/fdefault this :MOUSE_CLICKED nil)
  (JR/fdefault this :MOUSE_DRAGGED nil)
  (JR/fdefault this :MOUSE_MOVED nil)
  (JR/fdefault this :MOUSE_PRESSED_LABEL nil)
  (JR/fdefault this :MOUSE_RELEASED_LABEL nil)
  (JR/fdefault this :MOUSE_CLICKED_LABEL nil)
  (JR/fdefault this :MOUSE_DRAGGED_LABEL nil)
  (JR/fdefault this :MOUSE_MOVED_LABEL nil)
    (JR/fset this :MOUSE_PRESSED "mousePressed")
    (JR/fset this :MOUSE_RELEASED "mouseReleased")
    (JR/fset this :MOUSE_CLICKED "mouseClicked")
    (JR/fset this :MOUSE_DRAGGED "mouseDragged")
    (JR/fset this :MOUSE_MOVED "mouseMoved")
    (JR/fset this :MOUSE_PRESSED_LABEL (str (JR/s "MousePressed") (JR/s (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COLON_SEP))))
    (JR/fset this :MOUSE_RELEASED_LABEL (str (JR/s "MouseReleased") (JR/s (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COLON_SEP))))
    (JR/fset this :MOUSE_CLICKED_LABEL (str (JR/s "MouseClicked") (JR/s (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COLON_SEP))))
    (JR/fset this :MOUSE_DRAGGED_LABEL (str (JR/s "MouseDragged") (JR/s (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COLON_SEP))))
    (JR/fset this :MOUSE_MOVED_LABEL (str (JR/s "MouseMoved") (JR/s (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COLON_SEP))))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'MouseStrings)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (MouseStrings/jstatic_instance)))



