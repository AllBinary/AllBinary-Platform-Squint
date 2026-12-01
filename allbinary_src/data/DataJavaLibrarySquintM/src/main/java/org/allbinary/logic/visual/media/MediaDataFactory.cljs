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
;; package org.allbinary.logic.visual.media

(ns MediaDataFactory (:require-macros [JR]))

(JR/register 'MediaDataFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (MediaDataFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :AVI nil)
  (JR/fdefault this :BMP nil)
  (JR/fdefault this :CEL nil)
  (JR/fdefault this :FITS nil)
  (JR/fdefault this :FLI nil)
  (JR/fdefault this :GBR nil)
  (JR/fdefault this :GIF nil)
  (JR/fdefault this :GIH nil)
  (JR/fdefault this :JPG nil)
  (JR/fdefault this :PIX nil)
  (JR/fdefault this :PNG nil)
  (JR/fdefault this :PNM nil)
  (JR/fdefault this :PSD nil)
  (JR/fdefault this :PSP nil)
  (JR/fdefault this :PS nil)
  (JR/fdefault this :SGI nil)
  (JR/fdefault this :SWF nil)
  (JR/fdefault this :TGA nil)
  (JR/fdefault this :TIFF nil)
  (JR/fdefault this :WMF nil)
    (JR/fset this :AVI (MediaData/jnew_1 "avi"))
    (JR/fset this :BMP (MediaData/jnew_1 "bmp"))
    (JR/fset this :CEL (MediaData/jnew_1 "cel"))
    (JR/fset this :FITS (MediaData/jnew_1 "fits"))
    (JR/fset this :FLI (MediaData/jnew_1 "fli"))
    (JR/fset this :GBR (MediaData/jnew_1 "gbr"))
    (JR/fset this :GIF (MediaData/jnew_1 "gif"))
    (JR/fset this :GIH (MediaData/jnew_1 "gih"))
    (JR/fset this :JPG (MediaData/jnew_1 "jpg"))
    (JR/fset this :PIX (MediaData/jnew_1 "pix"))
    (JR/fset this :PNG (MediaData/jnew_1 "png"))
    (JR/fset this :PNM (MediaData/jnew_1 "pnm"))
    (JR/fset this :PSD (MediaData/jnew_1 "psd"))
    (JR/fset this :PSP (MediaData/jnew_1 "psp"))
    (JR/fset this :PS (MediaData/jnew_1 "ps"))
    (JR/fset this :SGI (MediaData/jnew_1 "SGI"))
    (JR/fset this :SWF (MediaData/jnew_1 "swf"))
    (JR/fset this :TGA (MediaData/jnew_1 "tga"))
    (JR/fset this :TIFF (MediaData/jnew_1 "tiff"))
    (JR/fset this :WMF (MediaData/jnew_1 "wmf"))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'MediaDataFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (MediaDataFactory/jstatic_instance)))



