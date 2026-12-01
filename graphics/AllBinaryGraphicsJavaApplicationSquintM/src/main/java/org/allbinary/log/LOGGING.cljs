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
;; package org.allbinary.log

(ns LOGGING (:require-macros [JR]))

(JR/register 'LOGGING nil '[])

(def jsv_logging (atom nil))
(def jsv_GRAPHICSPAINT (atom nil))
(def jsv_GRAPHICSCREATION (atom nil))
(def jsv_GRAPHICSDELETION (atom nil))
(def jsv_LOADINGERROR (atom nil))
(def jsv_MENUEVENT (atom nil))
(def jsv_MOUSEEVENT (atom nil))
(def jsv_KEYEVENT (atom nil))
(def jsv_ACTIONEVENT (atom nil))
(def jsv_ADJUSTMENTEVENT (atom nil))
(def jsv_COMPONENTEVENT (atom nil))
(def jsv_CONTAINEREVENT (atom nil))
(def jsv_FOCUSEVENT (atom nil))
(def jsv_HIERARCHYEVENT (atom nil))
(def jsv_INPUTEVENT (atom nil))
(def jsv_INVOCATIONEVENT (atom nil))
(def jsv_ITEMEVENT (atom nil))
(def jsv_PAINTEVENT (atom nil))
(def jsv_TEXTEVENT (atom nil))
(def jsv_WINDOWEVENT (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_logging [] (JR/ensure-init jclinit-state jclinit) @jsv_logging)
(defn jstatic_set_logging [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_logging v))
(defn jstatic_GRAPHICSPAINT [] (JR/ensure-init jclinit-state jclinit) @jsv_GRAPHICSPAINT)
(defn jstatic_set_GRAPHICSPAINT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_GRAPHICSPAINT v))
(defn jstatic_GRAPHICSCREATION [] (JR/ensure-init jclinit-state jclinit) @jsv_GRAPHICSCREATION)
(defn jstatic_set_GRAPHICSCREATION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_GRAPHICSCREATION v))
(defn jstatic_GRAPHICSDELETION [] (JR/ensure-init jclinit-state jclinit) @jsv_GRAPHICSDELETION)
(defn jstatic_set_GRAPHICSDELETION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_GRAPHICSDELETION v))
(defn jstatic_LOADINGERROR [] (JR/ensure-init jclinit-state jclinit) @jsv_LOADINGERROR)
(defn jstatic_set_LOADINGERROR [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LOADINGERROR v))
(defn jstatic_MENUEVENT [] (JR/ensure-init jclinit-state jclinit) @jsv_MENUEVENT)
(defn jstatic_set_MENUEVENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MENUEVENT v))
(defn jstatic_MOUSEEVENT [] (JR/ensure-init jclinit-state jclinit) @jsv_MOUSEEVENT)
(defn jstatic_set_MOUSEEVENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MOUSEEVENT v))
(defn jstatic_KEYEVENT [] (JR/ensure-init jclinit-state jclinit) @jsv_KEYEVENT)
(defn jstatic_set_KEYEVENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_KEYEVENT v))
(defn jstatic_ACTIONEVENT [] (JR/ensure-init jclinit-state jclinit) @jsv_ACTIONEVENT)
(defn jstatic_set_ACTIONEVENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ACTIONEVENT v))
(defn jstatic_ADJUSTMENTEVENT [] (JR/ensure-init jclinit-state jclinit) @jsv_ADJUSTMENTEVENT)
(defn jstatic_set_ADJUSTMENTEVENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ADJUSTMENTEVENT v))
(defn jstatic_COMPONENTEVENT [] (JR/ensure-init jclinit-state jclinit) @jsv_COMPONENTEVENT)
(defn jstatic_set_COMPONENTEVENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_COMPONENTEVENT v))
(defn jstatic_CONTAINEREVENT [] (JR/ensure-init jclinit-state jclinit) @jsv_CONTAINEREVENT)
(defn jstatic_set_CONTAINEREVENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CONTAINEREVENT v))
(defn jstatic_FOCUSEVENT [] (JR/ensure-init jclinit-state jclinit) @jsv_FOCUSEVENT)
(defn jstatic_set_FOCUSEVENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FOCUSEVENT v))
(defn jstatic_HIERARCHYEVENT [] (JR/ensure-init jclinit-state jclinit) @jsv_HIERARCHYEVENT)
(defn jstatic_set_HIERARCHYEVENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_HIERARCHYEVENT v))
(defn jstatic_INPUTEVENT [] (JR/ensure-init jclinit-state jclinit) @jsv_INPUTEVENT)
(defn jstatic_set_INPUTEVENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_INPUTEVENT v))
(defn jstatic_INVOCATIONEVENT [] (JR/ensure-init jclinit-state jclinit) @jsv_INVOCATIONEVENT)
(defn jstatic_set_INVOCATIONEVENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_INVOCATIONEVENT v))
(defn jstatic_ITEMEVENT [] (JR/ensure-init jclinit-state jclinit) @jsv_ITEMEVENT)
(defn jstatic_set_ITEMEVENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ITEMEVENT v))
(defn jstatic_PAINTEVENT [] (JR/ensure-init jclinit-state jclinit) @jsv_PAINTEVENT)
(defn jstatic_set_PAINTEVENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PAINTEVENT v))
(defn jstatic_TEXTEVENT [] (JR/ensure-init jclinit-state jclinit) @jsv_TEXTEVENT)
(defn jstatic_set_TEXTEVENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TEXTEVENT v))
(defn jstatic_WINDOWEVENT [] (JR/ensure-init jclinit-state jclinit) @jsv_WINDOWEVENT)
(defn jstatic_set_WINDOWEVENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_WINDOWEVENT v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_logging (BasicArrayListD/jnew_0))
    (reset! jsv_GRAPHICSPAINT (LOGGING/jnew_1 "Graphics Paint"))
    (reset! jsv_GRAPHICSCREATION (LOGGING/jnew_1 "Graphics Creation"))
    (reset! jsv_GRAPHICSDELETION (LOGGING/jnew_1 "Graphics Deletion"))
    (reset! jsv_LOADINGERROR (LOGGING/jnew_1 "Loading Error"))
    (reset! jsv_MENUEVENT (LOGGING/jnew_1 "Menu Action Event"))
    (reset! jsv_MOUSEEVENT (LOGGING/jnew_1 "Mouse Action Event"))
    (reset! jsv_KEYEVENT (LOGGING/jnew_1 "Keyboard Action Event"))
    (reset! jsv_ACTIONEVENT (LOGGING/jnew_1 "Action Event"))
    (reset! jsv_ADJUSTMENTEVENT (LOGGING/jnew_1 "Adjustment Action Event"))
    (reset! jsv_COMPONENTEVENT (LOGGING/jnew_1 "Component Action Event"))
    (reset! jsv_CONTAINEREVENT (LOGGING/jnew_1 "Container Action Event"))
    (reset! jsv_FOCUSEVENT (LOGGING/jnew_1 "Focus Action Event"))
    (reset! jsv_HIERARCHYEVENT (LOGGING/jnew_1 "Hierarchy Action Event"))
    (reset! jsv_INPUTEVENT (LOGGING/jnew_1 "Input Action Event"))
    (reset! jsv_INVOCATIONEVENT (LOGGING/jnew_1 "Invocation Action Event"))
    (reset! jsv_ITEMEVENT (LOGGING/jnew_1 "Item Action Event"))
    (reset! jsv_PAINTEVENT (LOGGING/jnew_1 "Paint Action Event"))
    (reset! jsv_TEXTEVENT (LOGGING/jnew_1 "Text Action Event"))
    (reset! jsv_WINDOWEVENT (LOGGING/jnew_1 "Window Action Event"))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  this)

    
(defn jinit_1 [this p_value]
  (let [ l_value (volatile! p_value)]
    nil (jinitfields this)
        (JR/fset this :name @l_value)
        (JR/invoke (LOGGING/jstatic_logging) :jm_add_1 @l_value))
  this)

(defn jnew_1 [p_value ]
  (let [o (JR/alloc 'LOGGING)] (jinit_1 o p_value) o))

    
(defn jm_contains_1 [p_logType]
  (let [this nil l_logType (volatile! p_logType)]
        (JR/invoke (LOGGING/jstatic_logging) :jm_contains_1 (JR/to-string-of @l_logType))))

    
(defn jm_toString_0 [this]
  (let []
        (JR/fget this :name)))



