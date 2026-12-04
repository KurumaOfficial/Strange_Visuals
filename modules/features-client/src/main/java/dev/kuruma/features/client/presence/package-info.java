/**
 * Rich Presence for the chat application (ADR-0420..0422): what the player is doing, shown with a
 * picture and a line that change by frame through the four seasons. The connection is made over the
 * application's local IPC socket by this module alone, on a thread of its own.
 */
package dev.kuruma.features.client.presence;
