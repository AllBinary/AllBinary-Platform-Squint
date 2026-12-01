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
;; package org.allbinary.logic.communication.http.file.upload

(ns HttpFilePermissions (:require-macros [JR]))

(JR/register 'HttpFilePermissions nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :file nil)
  (JR/fdefault this :userRoles nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :userRoles (BasicArrayListD/jnew_0))
  this)

    
(defn jinit_1 [this p_fullPath]
  (let [ l_fullPath (volatile! p_fullPath)]
    nil (jinitfields this)
        (JR/fset this :file (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 (AbPath/jnew_2 (JR/invoke @l_fullPath :jm_toFileSystemString_0) (JR/fget (JR/scall 'FileUploadData :jm_getInstance_0) :FILE))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Loading Privileges: ") (JR/s (JR/invoke @l_fullPath :jm_toFileSystemString_0))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (if (JR/invoke this :jm_isFile_0)
            (do
            (JR/invoke (JR/fget this :userRoles) :jm_add_1 (JR/fget (JR/scall 'BasicUserRoleFactory :jm_getInstance_0) :ADMINISTRATOR))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "User Roles: ") (JR/s (JR/fget this :userRoles))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(defn jnew_1 [p_fullPath ]
  (let [o (JR/alloc 'HttpFilePermissions)] (jinit_1 o p_fullPath) o))

    
(defn jm_isFile_0 [this]
  (let []
        (JR/invoke (JR/fget this :file) :jm_isFile_0)))

    
(defn jm_getUserRoles_0 [this]
  (let []
        (JR/fget this :userRoles)))



